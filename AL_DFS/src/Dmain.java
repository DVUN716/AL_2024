import java.util.*;
public class Dmain {
	public static void main(String[] args) {
	
/*		int[][] weight = { 
				{ 0, 1, 1, 0, 0, 0, 0, 0, 0, 0},
				{ 1, 0, 0, 1, 0, 0, 0, 0, 0, 0},
				{ 1, 0, 0, 1, 0, 0, 0, 0, 0, 0}, 
				{ 0, 1, 1, 0, 0, 0, 0, 0, 1, 1},
				{ 0, 0, 0, 0, 0, 1, 0, 0, 0, 0}, 
				{ 0, 0, 0, 0, 1, 0, 1, 1, 0, 0}, 
				{ 0, 0, 0, 0, 0, 1, 0, 1, 0, 0}, 
				{ 0, 0, 0, 0, 0, 1, 1, 0, 0, 0},
				{ 0, 0, 0, 1, 0, 0, 0, 0, 0, 0},
				{ 0, 0, 0, 1, 0, 0, 0, 0, 0, 0}
		};
*/
		int N = 10;
		List<Edge>[] adjList = new List[N];
		adjList[0] = new LinkedList<>(); 
			Edge e2 = new Edge(2); adjList[0].add(e2);
			Edge e1 = new Edge(1); adjList[0].add(e1);
			
		adjList[1] = new LinkedList<>(); 
			Edge e4 = new Edge(3); adjList[1].add(e4);
			Edge e3 = new Edge(0); adjList[1].add(e3);
			
		adjList[2] = new LinkedList<>(); 
			Edge e6 = new Edge(3); adjList[2].add(e6);
			Edge e5 = new Edge(0); adjList[2].add(e5);
			
		adjList[3] = new LinkedList<>(); 
			Edge e8 = new Edge(9); adjList[3].add(e8);
			Edge e9 = new Edge(8); adjList[3].add(e9);
			Edge e10 = new Edge(2); adjList[3].add(e10);
			Edge e7 = new Edge(1); adjList[3].add(e7);
			
		adjList[4] = new LinkedList<>(); Edge e11 = new Edge(5); adjList[4].add(e11);
			
		adjList[5] = new LinkedList<>(); Edge e12 = new Edge(7); adjList[5].add(e12);
			Edge e13 = new Edge(6); adjList[5].add(e13);
			Edge e14 = new Edge(4); adjList[5].add(e14);
			
		adjList[6] = new LinkedList<>(); Edge e15 = new Edge(7); adjList[6].add(e15);
			Edge e16 = new Edge(5); adjList[6].add(e16);
			
		adjList[7] = new LinkedList<>(); Edge e17 = new Edge(6); adjList[7].add(e17);
			Edge e18 = new Edge(5); adjList[7].add(e18);
			
		adjList[8] = new LinkedList<>(); Edge e19 = new Edge(3); adjList[8].add(e19);

		adjList[9] = new LinkedList<>(); Edge e20 = new Edge(3); adjList[9].add(e20);

		//인접 행렬 생성
		int[][] adjMatrix = new int[N][N];

		for (int i = 0; i < N; i++) {
			for (Edge edge : adjList[i]) {
				adjMatrix[i][edge.adjvertex] = 1;
			}
		}

		// 인접 행렬 출력
		for (int i = 0; i < N; i++) {
			System.out.print("{");
			for (int j = 0; j < N; j++) {
				if(j==N-1){ // 배열의 마지막 값이면 , 출력 하지 않기
					System.out.print(adjMatrix[i][j] + " ");
				} else {
					System.out.print(adjMatrix[i][j] + ", ");
				}
			}
			System.out.print("}");
			System.out.println();
		}
		System.out.println();

		System.out.printf("DFS 방문 순서: ");
		DFS d = new DFS(adjList);

		System.out.println();
	}
}
