public class AllPairsShortestPath {
    static final int INF = 99999; // 무한대 값 (간선이 없을 때의 가중치)

    // 플로이드-워셜 알고리즘을 사용하여 모든 쌍 최단 경로를 찾는 메서드
    void findAllPairShortestPath(int graph[][], int n) {
        // 입력 그래프를 복사하여 D 배열을 초기화
        int[][] D = new int[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                D[i][j] = graph[i][j];
            }
        }

        // 플로이드-워셜 알고리즘: 동적 계획법을 사용하여 모든 쌍 최단 경로 계산
        for (int k = 0; k < n; k++) { // 중간 노드 k
            for (int i = 0; i < n; i++) { // 시작 노드 i
                for (int j = 0; j < n; j++) { // 종료 노드 j
                    if (D[i][k] + D[k][j] < D[i][j]) {
                        D[i][j] = D[i][k] + D[k][j]; // 최단 경로 업데이트
                    }
                }
            }
        }

        // 결과 출력
        printSolution(D, n);
    }

    // 최단 거리 행렬을 출력하는 메서드
    void printSolution(int dist[][], int n) {
        System.out.println("모든 두 정점들의 쌍사이의 최단 거리 행렬");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (dist[i][j] == INF)
                    System.out.print("INF ");
                else
                    System.out.print(dist[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        int graph[][] = {
                {0, INF, 2, INF},
                {1, 0, INF, INF},
                {INF, 8, 0, 3},
                {6, 4, INF, 0}
        };
        int n = 4;
        AllPairsShortestPath a = new AllPairsShortestPath();
        // 최단 거리 행렬을 계산한 후 출력한다
        a.findAllPairShortestPath(graph, n);
    }
}
