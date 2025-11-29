import java.util.*;
import java.io.*;

public class DFS {
    int N; // 그래프 정점의 수
    List<Edge> [] graph;
    private boolean[] visitied; // DFS 수행 중 방문한 정점을 true로
    public DFS(List<Edge>[] adjList) { // 생성자
        N = adjList.length;
        graph = adjList;
        visitied = new boolean [N];
        for(int i = 0; i < N; i++){
            visitied[i] = false; // 배열 초기화
        }
        for(int i = 0; i < N; i++){
            if(!visitied[i]){
                dfs(i);
            }
        }
    }

    private void dfs(int i){
        visitied[i] = true; // 정점 i가 방문되어 visitied[i]를 true로
        System.out.print(i + " "); // 정점 i가 방문되었음을 출력
        for(Edge e : graph[i]) { // 정점 i에 인접한 각 정점에 대해
            if(!visitied[e.adjvertex]){ // 정점 i에 인접한 정점이 방문 안 되었으면 순환 호출
                dfs(e.adjvertex);
            }
        }
    }
}
