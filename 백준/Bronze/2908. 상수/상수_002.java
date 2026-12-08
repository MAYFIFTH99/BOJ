import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Scanner;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        StringBuilder A = new StringBuilder();
        StringBuilder B = new StringBuilder();

        A = new StringBuilder(st.nextToken());
        B = new StringBuilder(st.nextToken());

        int intA = Integer.parseInt(A.reverse().toString());
        int intB = Integer.parseInt(B.reverse().toString());

        if (intA > intB) {
            System.out.println(intA);
        } else {
            System.out.println(intB);
        }
    }
}