import java.io.IOException;
import java.util.Scanner;


public class Main {

    public static void main(String[] args) throws IOException {
        // 9줄에 걸쳐 자연수를 입력,

        // 첫째 줄에 최댓값을, 둘째 줄에 몇 번째인지 출력

        Scanner sc = new Scanner(System.in);

        int max = 0;

        int index=0;
        for (int i = 0; i < 9; i++) {
            int num = sc.nextInt(); // 100 미만.

            if(num > max) {
                max = num;
                index = i;
            }
        }
        System.out.println(max);
        System.out.println(index+1);

    }
}