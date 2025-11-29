import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class TopologicalSort1 { // 순방향 정렬
    int N; // 그래프 정점 수
    int[] indegree; // 각 정점의 진입 차수를 저장할 배열
    List<Integer>[] adjList; // 인접 리스트 형태의 입력 그래프
    List<Integer> sequence; // 위상 정렬 순서를 담을 리스트

    public TopologicalSort1(List<Integer>[] graph) { // 생성자
        N = graph.length;
        indegree = new int[N];
        adjList = graph;
        sequence = new ArrayList<>();

        // 각 정점의 진입 차수를 계산
        for (int i = 0; i < N; i++) {
            for (int node : adjList[i]) {
                indegree[node]++;
            }
        }
    }

    public List<Integer> tsort() { // 위상 정렬 수행
        Queue<Integer> queue = new LinkedList<>();

        // 진입 차수가 0인 정점을 큐에 추가
        for (int i = 0; i < N; i++) {
            if (indegree[i] == 0) {
                queue.add(i);
            }
        }

        // BFS를 이용한 위상 정렬
        while (!queue.isEmpty()) {
            int u = queue.poll();
            sequence.add(u);

            // u에서 진출하는 모든 간선을 제거
            for (int v : adjList[u]) {
                indegree[v]--;
                if (indegree[v] == 0) {
                    queue.add(v);
                }
            }
        }

        // 사이클이 존재하는 경우
        if (sequence.size() != N) {
            return new ArrayList<>(); // 빈 리스트 반환
        }

        return sequence; // 위상 정렬 순서 반환
    }
}
