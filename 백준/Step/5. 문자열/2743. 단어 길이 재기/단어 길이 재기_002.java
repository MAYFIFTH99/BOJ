import java.io.IOException;
import java.util.Scanner;


public class Main {
    public static void main(String[] args) throws IOException {

        Scanner sc = new Scanner(System.in);
        String S =  sc.nextLine();

        char[] arr = S.toCharArray();
        System.out.println(arr.length);
    }
}