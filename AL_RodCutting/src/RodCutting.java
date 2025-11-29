public class RodCutting {

    // 분할 정복을 이용한 방법
    public static int cutRod_DC(int[] p, int i) {
        // 길이가 0이면 최대 판매 금액은 0
        if (i == 0) return 0;

        int maxSell = 0;
        // 길이 j로 막대를 자를 때 최대 판매 금액을 계산
        for (int j = 1; j <= i; j++) {
            maxSell = Math.max(maxSell, p[j - 1] + cutRod_DC(p, i - j));
        }
        return maxSell;
    }

    // 동적 계획법을 이용한 방법
    public static int cutRod_DP(int[] p, int n) {
        // 최대 판매 금액을 저장할 배열 선언
        int[] maxSell = new int[n + 1];
        // 길이가 0인 경우 최대 판매 금액은 0
        maxSell[0] = 0;

        // 길이 j에 대해 최대 판매 금액을 계산
        for (int j = 1; j <= n; j++) {
            int maxVal = 0;
            // 길이 k로 막대를 자를 때 최대 판매 금액을 계산
            for (int k = 1; k <= j; k++) {
                maxVal = Math.max(maxVal, p[k - 1] + maxSell[j - k]);
            }
            maxSell[j] = maxVal;
        }
        return maxSell[n];
    }

    public static void main(String args[]) {
        int[] A = new int[] {2, 5, 9, 10}; // 각 길이별 막대의 판매 가격
        int size = A.length;

        System.out.println("분할 정복을 이용하여 구한 최대 판매 금액: " + cutRod_DC(A, size));
        System.out.println("동적 계획을 이용하여 구한 최대 판매 금액: " + cutRod_DP(A, size));
    }
}
