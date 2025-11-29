import java.util.*;

public class main {
    public static void main(String[] arg) {
        // 전체 집합 U
        Set<Integer> U = new HashSet<>(Set.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10));

        // 부분 집합 리스트 F
        List<Set<Integer>> F = new ArrayList<>();
        F.add(new HashSet<>(Set.of(1, 2, 3, 8)));          // S1
        F.add(new HashSet<>(Set.of(1, 2, 3, 4, 8)));      // S2
        F.add(new HashSet<>(Set.of(1, 2, 3, 4)));         // S3
        F.add(new HashSet<>(Set.of(2, 3, 4, 5, 7, 8)));   // S4
        F.add(new HashSet<>(Set.of(4, 5, 6, 7)));         // S5
        F.add(new HashSet<>(Set.of(5, 6, 7, 9, 10)));     // S6
        F.add(new HashSet<>(Set.of(4, 5, 6, 7)));         // S7
        F.add(new HashSet<>(Set.of(1, 2, 4, 8)));         // S8
        F.add(new HashSet<>(Set.of(6, 9)));               // S9
        F.add(new HashSet<>(Set.of(6, 10)));              // S10

        // 선택된 집합의 인덱스를 저장할 리스트
        List<Integer> cover = new ArrayList<>();

        // U가 비어있지 않을 때까지 반복
        while (!U.isEmpty()) {
            Set<Integer> bestSet = null;
            int maxOverlap = -1;

            // 가장 많은 원소를 커버하는 집합을 찾기
            for (Set<Integer> set : F) {
                Set<Integer> intersection = new HashSet<>(set);
                intersection.retainAll(U);

                if (intersection.size() > maxOverlap) {
                    maxOverlap = intersection.size();
                    bestSet = set;
                }
            }

            // 최적의 집합을 찾은 경우
            if (bestSet != null) {
                cover.add(F.indexOf(bestSet) + 1);
                U.removeAll(bestSet);
            } else {
                break;
            }
        }

        // 선택된 집합을 출력
        System.out.print("집합 커버 C: ");
        for (int i = 0; i < cover.size(); i++) {
            if (i > 0) {
                System.out.print(", ");
            }
            System.out.print("S" + cover.get(i));
        }
    }
}

