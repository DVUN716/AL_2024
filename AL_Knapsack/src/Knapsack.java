public class Knapsack {
    public static void main(String args[]) {
        int value[] = {25, 15, 20, 30}; // 물건의 가치 배열
        int weight[] = {3, 1, 2, 4}; // 물건의 무게 배열
        int C = 7; // 배낭의 용량
        int n = value.length;
        System.out.println("최대 가치 = " + knapSack(C, weight, value, n));
    }

    public static int knapSack(int C, int weight[], int value[], int n) {
        int K[][] = new int[n+1][C+1];

        // 배낭의 용량이 0일 때
        for (int i = 0; i <= n; i++) {
            K[i][0] = 0;
        }

        // 물건 0이란 어떤 물건도 고려하지 않을 때
        for (int w = 0; w <= C; w++) {
            K[0][w] = 0;
        }

        // i는 물건을 나타내고 w는 배낭의 임시 용량을 나타냄
        for (int i = 1; i <= n; i++) {
            for (int w = 1; w <= C; w++) {
                // 물건 i의 무게가 임시 배낭 용량을 초과하면
                if (weight[i-1] > w) {
                    K[i][w] = K[i-1][w];
                } else {
                    // 물건 i를 배낭에 담지 않을 경우와 담을 경우 고려
                    K[i][w] = Math.max(K[i-1][w], K[i-1][w - weight[i-1]] + value[i-1]);
                }
            }
        }

        return K[n][C];
    }
}

