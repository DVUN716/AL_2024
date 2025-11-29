public class Huffman {
    private Entry[] a; // 힙을 저장할 배열
    private int N; // 힙의 크기

    // 생성자: 초기 힙 배열과 초기 크기로 초기화
    public Huffman(Entry[] harray, int initialSize) {
        a = harray;
        N = initialSize;
    }

    // 힙의 크기를 반환
    public int size() {
        return N;
    }

    // 힙의 두 요소를 교환
    private void swap(int i, int j) {
        Entry temp = a[i];
        a[i] = a[j];
        a[j] = temp;
    }

    // 힙을 생성 (배열을 힙으로 변환)
    public void createHeap() {
        for (int i = N / 2; i > 0; i--) {
            downheap(i); // 힙 속성을 유지하기 위해 하향 힙 연산 수행
        }
    }

    // 새로운 Entry를 힙에 삽입
    public void insert(Entry newEntry) {
        a[++N] = newEntry; // 힙의 마지막 위치에 새 항목 추가
        upheap(N); // 힙 속성을 유지하기 위해 상향 힙 연산 수행
    }

    // 하향 힙 연산: 힙 속성을 유지하기 위해 요소를 아래로 이동
    private void downheap(int i) {
        while (2 * i <= N) {
            int k = 2 * i;
            if (k < N && greater(k, k + 1)) {
                k++; // 자식 중 더 작은 요소 선택
            }
            if (!greater(i, k)) {
                break; // 힙 속성 유지
            }
            swap(i, k);
            i = k;
        }
    }

    // 상향 힙 연산: 힙 속성을 유지하기 위해 요소를 위로 이동
    private void upheap(int j) {
        while (j > 1 && greater(j / 2, j)) {
            swap(j / 2, j);
            j = j / 2;
        }
    }

    // 최소 요소(루트)를 삭제하고 반환
    public Entry deleteMin() {
        Entry min = a[1];
        swap(1, N--); // 루트를 힙의 마지막 요소와 교환하고 크기 감소
        a[N + 1] = null; // 마지막 요소 제거
        downheap(1); // 힙 속성을 유지하기 위해 하향 힙 연산 수행
        return min;
    }

    // 허프만 트리 생성
    public Entry createTree() {
        while (size() > 1) {
            Entry e1 = deleteMin(); // 가장 작은 두 요소 제거
            Entry e2 = deleteMin();
            Entry temp = new Entry(e1.getKey() + e2.getKey(),
                    e1.getValue() + e2.getValue(), e1, e2, " ");
            insert(temp); // 합성된 노드를 힙에 삽입
        }
        return deleteMin(); // 트리의 루트 반환
    }

    // 힙 요소 비교
    private boolean greater(int i, int j) {
        return a[i].getKey() > a[j].getKey();
    }

    // 힙 요소를 출력 (디버깅용)
    public void print() {
        for (int i = 1; i <= N; i++) {
            System.out.print("[" + a[i].getKey() + " " + a[i].getValue() + "] ");
        }
        System.out.println();
    }

    // 전위 순회: 허프만 코드를 생성하고 출력
    public void preorder(Entry node, String code) {
        if (node != null) {
            if (node.getLeft() == null && node.getRight() == null) {
                System.out.print(node.getValue() + ": " + code + "  ");
                node.setCode(code); // 리프 노드에 코드 설정
            }
            preorder(node.getLeft(), code + "0"); // 왼쪽 자식에 대해 0 추가
            preorder(node.getRight(), code + "1"); // 오른쪽 자식에 대해 1 추가
        }
    }
}
