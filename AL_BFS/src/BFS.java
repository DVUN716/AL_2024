import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class BFS {
    int N; // 그래프 정점의 수
    List<Edge>[] graph;
    private boolean[] visitied; // BFS 수행 중 방문한 정점의 원소를 true로 만든다.
    public BFS(List<Edge>[] adjList) { // 생성자
        N = adjList.length;
        graph = adjList;
        visitied = new boolean [N];
        for(int i = 0; i < N; i++){
            visitied[i] = false; // 배열 초기화
        }
        for(int i = 0; i < N; i++){
            if(!visitied[i]){
                bfs(i);
            }
        }
    }

    private void bfs(int i){
        Queue<Integer> q = new LinkedList<>(); // 큐 선언
        visitied[i] = true;
        q.add(i); // 큐에 시작 정점 s를 삽입
        while (!q.isEmpty()){
            int j = q.remove(); // 큐에서 정점 j를 가져옴
            System.out.print(j+" ");
            for(Edge e : graph[j]){ // 정점 j에 인접한 정점들 중 방문 안 된 정점 하나씩 방문
                if(!visitied[e.adjvertex]){
                    visitied[e.adjvertex] = true;
                    q.add(e.adjvertex); // 새로이 방문된 정점을 큐에 삽입
                }
            }
        }
    }
}
