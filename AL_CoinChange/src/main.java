import java.util.*;
import java.io.*;

public class main {
    public static void main(String[] arg) throws IOException {
        BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));

        // 사용자로부터 총 금액을 입력받음
        System.out.print("총 금액: ");
        int money = Integer.parseInt(bf.readLine());
        // 사용자로부터 사용 금액을 입력받음
        System.out.print("사용금액: ");
        int using = Integer.parseInt(bf.readLine());

        // 사용할 동전 종류를 배열로 정의
        int[] coin = {500, 100, 50, 10};
        // 잔돈 계산
        int change = money - using;
        // 각 동전의 개수를 세기 위한 변수
        int count = 0;
        // 동전 배열의 인덱스를 위한 변수
        int i = 0;

        // 잔돈 출력
        System.out.println("잔돈: " + change);
        // 잔돈이 0이 될 때까지 반복
        while (change != 0) {
            // 잔돈이 현재 동전보다 크거나 같은 동안 반복
            while (change >= coin[i]) {
                // 현재 동전을 잔돈에서 빼고
                change -= coin[i];
                // 해당 동전의 개수를 증가
                count++;
            }
            // 해당 동전의 개수를 출력
            System.out.println(coin[i] + "원의 개수: " + count);
            // 다음 동전의 개수를 세기 위해 count 초기화
            count = 0;
            // 다음 동전으로 이동
            i++;
        }
    }
}
