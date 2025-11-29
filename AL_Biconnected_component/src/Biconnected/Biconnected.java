package Biconnected;

import java.util.*;

public class Biconnected {
    private int N; // 그래프의 정점 수
    private List<Integer>[] adjList; // 인접 리스트 형태의 그래프
    private int[] dfsnum; // 각 정점의 DFS 방문 순서를 저장하는 배열
    private int[] lownum; // 각 정점의 lownum 값을 저장하는 배열
    private boolean[] visited; // 각 정점의 방문 여부를 저장하는 배열
    private Stack<Edge> stack; // 간선을 저장하는 스택
    private int sequence; // DFS 방문 순서 카운터

    // 간선을 표현하는 클래스
    private static class Edge {
        int u, v;
        Edge(int u, int v) {
            this.u = u;
            this.v = v;
        }
    }

    public Biconnected(List<Integer>[] graph) {
        N = graph.length;
        adjList = graph;
        dfsnum = new int[N];
        lownum = new int[N];
        visited = new boolean[N];
        stack = new Stack<>();
        sequence = 1;

        // dfsnum 배열을 0으로 초기화
        Arrays.fill(dfsnum, 0);
    }

    public void bc(int v, int u) { // Biconnected component를 찾는 메서드
        dfsnum[v] = lownum[v] = sequence++;
        visited[v] = true;
        for (int w : adjList[v]) { // v와 인접한 각 정점 w에 대해
            if (w != u && dfsnum[w] < dfsnum[v]) {
                stack.push(new Edge(v, w)); // 간선 (v, w)를 스택에 push
            }
            if (dfsnum[w] == 0) { // w가 방문 안 되었으면
                bc(w, v);
                lownum[v] = Math.min(lownum[v], lownum[w]);
                if (lownum[w] >= dfsnum[v]) { // v는 단절 정점
                    Edge e;
                    do {
                        e = stack.pop();
                        System.out.println("(" + e.u + ", " + e.v + ") ");
                    } while (e.u != v || e.v != w);
                    System.out.println("============");
                }
            } else if (w != u) { // (v, w)가 뒷간선이면
                lownum[v] = Math.min(lownum[v], dfsnum[w]);
            }
        }
    }
}
