import java.util.*;

public class main {
    public static void main(String[] arg) {
        int N = 4; // 물건의 종류 수
        int capacity = 40; // 배낭의 최대 용량
        int[] weight = {10, 15, 25, 50}; // 각 물건의 무게
        int[] unit_value = {60, 50, 4, 1}; // 각 물건의 단위 가치
        String[] name = {"백금", "금", "은", "주석"}; // 각 물건의 이름

        int value = 0; // 배낭에 담긴 물건의 총 가치
        int total_weight = 0; // 배낭에 담긴 물건의 총 무게
        int item = 0; // 현재 처리 중인 물건의 인덱스
        List<String> items_in_bag = new ArrayList<>(); // 배낭에 담긴 물건 리스트

        // 배낭에 물건을 담는 과정
        while (item < N && capacity >= total_weight + weight[item]) {
            // 현재 물건을 배낭에 추가할 수 있는 경우
            total_weight += weight[item]; // 총 무게에 현재 물건의 무게를 추가
            value += (weight[item] * unit_value[item]); // 총 가치에 현재 물건의 가치를 추가
            items_in_bag.add(name[item]); // 물건 이름을 리스트에 추가
            item++; // 다음 물건으로 이동
        }

        int partial = capacity - total_weight; // 배낭에 남은 용량

        if (item < N && partial > 0) {
            // 현재 물건을 부분적으로 배낭에 담을 수 있는 경우
            value += (partial * unit_value[item]); // 남은 용량만큼 현재 물건의 가치를 추가
            items_in_bag.add(name[item] + " (" + partial + "만큼)"); // 부분적으로 담긴 물건 이름을 리스트에 추가
        }

        // 배낭에 담긴 물건 리스트 출력
        System.out.println("배낭에 담은 물건 리스트: ");
        for (String item_name : items_in_bag) {
            System.out.println(item_name);
        }

        // 배낭 속의 물건 가치의 합 출력
        System.out.println("배낭 속의 물건 가치의 합: " + value / 10 + "만원");
    }
}

