import java.io.IOException;
import java.util.Scanner;


public class Main {
    public static void main(String[] args) throws IOException {

        Scanner sc = new Scanner(System.in);
        int T  = sc.nextInt();

        sc.nextLine();

        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < T; i++) {
            String str = sc.nextLine();
            char[] arr = str.toCharArray();
            char first = arr[0];
            char last = arr[arr.length - 1];

            sb.append(first).append(last).append('\n');
        }

        System.out.println(sb);
    }
}