public class main {
    public static void main(String args[]) {
        int A[] = {15, 22, 13, 27, 12, 10, 20, 25, 32};
        System.out.println("주어진 배열");
        printArray(A);
        quickSort(A, 0, A.length - 1);
        System.out.println("\n정렬된 배열");
        printArray(A);
    }

    // 배열 A[left]~A[right]를 정렬하는 메소드
    public static void quickSort(int[] A, int left, int right) {
        if (left < right) {
            // 피봇을 선택하고 A[left]와 자리를 바꾼 후 정렬
            int p = partition(A, left, right);
            // 피봇보다 작은 그룹에 대해 재귀 호출
            quickSort(A, left, p - 1);
            // 피봇보다 큰 그룹에 대해 재귀 호출
            quickSort(A, p + 1, right);
        }
    }

    // 피봇을 선택하고 정렬하는 메소드
    private static int partition(int[] A, int left, int right) {
        // 피봇을 선택 (여기서는 첫 번째 원소를 피봇으로 선택)
        int pivot = A[left];
        int i = left + 1;
        int j = right;

        while (i <= j) {
            // 피봇보다 큰 값을 찾을 때까지 i 증가
            while (i <= j && A[i] <= pivot) {
                i++;
            }
            // 피봇보다 작은 값을 찾을 때까지 j 감소
            while (i <= j && A[j] > pivot) {
                j--;
            }
            // i와 j가 교차하지 않은 경우 두 값을 교환
            if (i < j) {
                swap(A, i, j);
            }
        }
        // 피봇을 올바른 위치에 놓기 위해 A[left]와 A[j]를 교환
        swap(A, left, j);
        // 피봇의 최종 위치를 반환
        return j;
    }

    // 두 값을 교환하는 메소드
    private static void swap(int[] A, int i, int j) {
        int temp = A[i];
        A[i] = A[j];
        A[j] = temp;
    }

    // 배열을 출력하는 메소드
    public static void printArray(int[] A) {
        for (int num : A) {
            System.out.print(num + " ");
        }
        System.out.println();
    }
}
