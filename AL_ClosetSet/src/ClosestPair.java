import java.util.*;

class Point {
    int x, y;

    Point(int x, int y) {
        this.x = x;
        this.y = y;
    }

    // 두 점 사이의 거리 계산 메서드
    static double distance(Point p1, Point p2) {
        return Math.sqrt((p1.x - p2.x) * (p1.x - p2.x) + (p1.y - p2.y) * (p1.y - p2.y));
    }
}

public class ClosestPair {

    public static void main(String[] args) {
        // 30개의 임의의 점 생성
        Random rand = new Random();
        Point[] points = new Point[30];
        for (int i = 0; i < 30; i++) {
            points[i] = new Point(rand.nextInt(101), rand.nextInt(101));
        }

        // x-좌표로 정렬
        Arrays.sort(points, Comparator.comparingInt(p -> p.x));

        // 최근접 점의 쌍의 거리 계산
        double minDistance = closestPair(points);
        System.out.println("최근접 점의 쌍의 거리: " + minDistance);
    }

    // 최근접 점의 쌍의 거리를 찾는 함수
    public static double closestPair(Point[] points) {
        return closestPairRec(points, 0, points.length);
    }

    // 분할 정복 알고리즘을 이용하여 최근접 점의 쌍의 거리를 찾는 재귀 함수
    private static double closestPairRec(Point[] points, int left, int right) {
        int n = right - left;

        // 기저 사례: 2 또는 3개의 점의 경우
        if (n <= 3) {
            return bruteForce(points, left, right);
        }

        // 중간 지점을 기준으로 분할
        int mid = left + n / 2;
        Point midPoint = points[mid];

        // 왼쪽과 오른쪽의 최근접 점의 쌍
        double d1 = closestPairRec(points, left, mid);
        double d2 = closestPairRec(points, mid, right);

        // 두 영역에서의 최근접 점의 거리
        double d = Math.min(d1, d2);

        // 중간 영역에서의 최근접 점의 쌍의 거리 계산
        List<Point> strip = new ArrayList<>();
        for (int i = left; i < right; i++) {
            if (Math.abs(points[i].x - midPoint.x) < d) {
                strip.add(points[i]);
            }
        }

        // y-좌표로 정렬
        strip.sort(Comparator.comparingInt(p -> p.y));

        // 스트립 내에서 최근접 점의 쌍의 거리 계산
        return Math.min(d, stripClosest(strip, d));
    }

    // 기저 사례를 처리하는 메서드
    private static double bruteForce(Point[] points, int left, int right) {
        double minDist = Double.MAX_VALUE;
        for (int i = left; i < right; i++) {
            for (int j = i + 1; j < right; j++) {
                double dist = Point.distance(points[i], points[j]);
                if (dist < minDist) {
                    minDist = dist;
                }
            }
        }
        return minDist;
    }

    // 스트립 내에서 최근접 점의 쌍을 찾는 메서드
    private static double stripClosest(List<Point> strip, double d) {
        double minDist = d;
        int size = strip.size();
        for (int i = 0; i < size; i++) {
            for (int j = i + 1; j < size && (strip.get(j).y - strip.get(i).y) < minDist; j++) {
                double dist = Point.distance(strip.get(i), strip.get(j));
                if (dist < minDist) {
                    minDist = dist;
                }
            }
        }
        return minDist;
    }
}
