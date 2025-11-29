import java.util.HashMap;
import java.util.Map;

public class CoinChange {
    public static void main(String args[]) {
        int coins[] = {16, 10, 5, 1}; // 동전의 종류
        int N = 20; // 거스름돈
        makeChange(N, coins);
    }

    public static void makeChange(int n, int[] coins) {
        int[] C = new int[n + 1];
        int[] S = new int[n + 1]; // 사용된 동전을 추적하기 위한 배열

        // 모든 값을 무한대로 초기화
        for (int i = 1; i <= n; i++) {
            C[i] = Integer.MAX_VALUE;
        }

        // 0원을 만드는 데 필요한 동전의 수는 0
        C[0] = 0;

        // 동전의 액면가를 이용해 최소 동전 수 계산
        for (int j = 1; j <= n; j++) { // j는 1원부터 증가하는 (임시) 거스름돈 액수
            for (int i = 0; i < coins.length; i++) { // 모든 동전 종류에 대해 반복
                if (coins[i] <= j && C[j - coins[i]] + 1 < C[j]) {
                    C[j] = C[j - coins[i]] + 1;
                    S[j] = coins[i]; // 사용된 동전을 저장
                }
            }
        }

        if (C[n] == Integer.MAX_VALUE) {
            System.out.println("거스름돈을 만들 수 없습니다.");
        } else {
            // 동전 개수를 추적하기 위한 맵
            Map<Integer, Integer> coinCount = new HashMap<>();
            int amount = n;
            while (amount > 0) {
                int coin = S[amount];
                coinCount.put(coin, coinCount.getOrDefault(coin, 0) + 1);
                amount -= coin;
            }

            // 결과 출력
            for (int coin : coins) {
                if (coinCount.containsKey(coin)) {
                    System.out.println(coin + "원 짜리 동전 " + coinCount.get(coin) + "개");
                }
            }
        }
    }
}
