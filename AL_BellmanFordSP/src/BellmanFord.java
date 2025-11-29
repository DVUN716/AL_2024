public class BellmanFord {
    public static final int INF = Integer.MAX_VALUE;
    private int D[];
    private int previous[]; // 경로 추출을 위해
    private int N;

    public BellmanFord(int numOfVertices) {
        N = numOfVertices;
        D = new int[N]; // 최단 거리 저장
        previous = new int[N]; // 최단 경로 추출하기 위해
    }

    public void shortestPath(int s, int adjMatrix[][]){
        for(int i = 0; i < N; i++) {
            D[i] = INF; // 초기화
            D[s] = 0;
            previous[s] = 0;
        }
        for(int k = 0; k < N-1; k++){ // 총 N-1번 반복
            for(int i = 0; i < N; i++){
                for(int j = 0; j < N; j++){
                    if(adjMatrix[i][j] != INF){
                        if(D[j] > D[i] + adjMatrix[i][j]){
                            D[j] = D[i] + adjMatrix[i][j]; // 간선 완화
                            previous[j] = i; // i 덕분에 j까지 거리가 단축됨
                        }
                    }
                }
            }
        }
    }

    public void printPaths(int s) { // 결과 출력 메소드
        // 최단 거리를 출력
        System.out.println("정점 0으로부터의 최단 거리");
        for (int i = 1; i < N; i++) { // 정점 1부터 N-1까지 반복
            System.out.println("[" + s + ", " + i + "] = " + D[i]); // 정점 s부터 i까지의 최단 거리를 출력
        }

        System.out.printf("\n정점 0으로부터의 최단 경로\n");
        for (int i = 0; i < N; i++) { // 모든 정점에 대해 반복
            if (i != s) { // 정점 s는 제외
                int vertex = i; // 현재 정점
                System.out.print(vertex); // 현재 정점 출력

                while (previous[vertex] != s) { // 시작 정점 s에 도달할 때까지 반복
                    System.out.print("<-" + previous[vertex]); // 이전 정점 출력
                    vertex = previous[vertex]; // 이전 정점을 현재 정점으로 갱신
                }

                System.out.println("<-" + s); // 시작 정점 s 출력
            }
        }
    }
}
