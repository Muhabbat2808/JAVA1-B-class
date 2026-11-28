import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sc.useLocale(Locale.US);                 // 소수점을 . 으로 입력받기 위해
        System.out.print("초기 높이 X(m)를 입력하세요: ");
        double h = sc.nextDouble();
        double total = 0;

        for (int i = 1; i <= 10; i++) {
            System.out.printf(Locale.US, "공의 %d번째 낙하 높이: %.4f m%n", i, h);
            if (i == 1) total += h;              // 처음에는 낙하만
            else        total += 2 * h;          // 이후에는 올라갔다 내려옴
            h = h * 2 / 3;                       // 다음 높이는 2/3
        }
        System.out.printf(Locale.US, "총 이동 거리: %.4f m%n", total);
    }
}