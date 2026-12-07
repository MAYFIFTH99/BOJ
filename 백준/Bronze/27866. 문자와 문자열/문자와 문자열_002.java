import java.io.IOException;
import java.util.Scanner;


public class Main {
    public static void main(String[] args) throws IOException {

        Scanner sc = new Scanner(System.in);
        String S =  sc.nextLine();
        int i = sc.nextInt();

        char[] arr = S.toCharArray();
        System.out.println(arr[i-1]);
    }
}