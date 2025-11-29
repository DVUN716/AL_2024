import java.util.Random;

public class main {
    public static void main(String[] args) {
        int A[] = {48, 12, 70, 38, 75, 67, 96, 52, 81};
        int k = 5;
        System.out.println(k + "번째로 작은 요소: " +
                selection(A, 0, A.length - 1, k));
    }

    public static int selection(int[] A, int left, int right, int k) {
        //배열에 요소가 하나만 남았을 때, 그 요소를 반환한다.
        if (left == right) {
            return A[left];
        }

        // 피봇을 랜덤하게 선택하고, 피봇과 A[left]의 자리를 바꾼다.
        Random rand = new Random();
        int pivotIndex = left + rand.nextInt(right - left + 1);
        swap(A, left, pivotIndex);

        // 피봇을 기준으로 분할한다.
        int p = partition(A, left, right);

        // Small group의 크기를 계산한다.
        int S = p - left + 1;

        // k와 S를 비교하여 적절한 부분 배열에서 재귀 호출한다.
        if (k < S) {
            // k가 Small group 안에 있으면, Small group에서 재귀 호출한다.
            return selection(A, left, p - 1, k);
        } else if (k == S) {
            // 피봇이 k번재 작은 요소일 때, 피봇을 반환한다.
            return A[p];
        } else {
            // k가 Large group안에 있으면, Large group에서 재귀 호출한다.
            return selection(A, p + 1, right, k - S);
        }
    }

    private static int partition(int[] A, int left, int right) {
        int pivot = A[left];
        int i = left;

        // 피봇보다 작은 요소들을 왼쪽으로 옮긴다.
        for (int j = left + 1; j <= right; j++) {
            if (A[j] < pivot) {
                i++;
                swap(A, i, j);
            }
        }

        //피봇을 정렬된 위치로 옮긴다.
        swap(A, left, i);
        return i;
    }

    //배열 A의 두 요소를 교환하는 함수.
    private static void swap(int[] A, int i, int j) {
        int temp = A[i];
        A[i] = A[j];
        A[j] = temp;
    }
}
