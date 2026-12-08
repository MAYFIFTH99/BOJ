import java.io.IOException;
import java.util.Scanner;


public class Main {

    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();
        sc.nextLine();
        String str = sc.nextLine();

        char[] arr = str.toCharArray();

        int sum = 0;
        for (int i = 0; i < N; i++) {
            sum += (int) arr[i] - 48;
        }

        System.out.println(sum); // 1->49 -48 필요

    }
}