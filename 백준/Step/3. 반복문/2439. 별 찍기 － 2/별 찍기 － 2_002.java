import java.io.IOException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();

        StringBuilder sb;

        int cnt = 0;
        for (int i = 1; i <= N; i++) { // N줄 고정
            sb = new StringBuilder();
            cnt = N-i; // 4
            int starCnt = i;

            while (cnt-- > 0) {
                sb.append(' ');
            }

            while (starCnt-- > 0) {
                sb.append('*');
            }

            System.out.println(sb.toString());
            sb.append('\n');
            // N-i개의 공백 -> i개의 * -> 줄바꿈

        }
    }
}