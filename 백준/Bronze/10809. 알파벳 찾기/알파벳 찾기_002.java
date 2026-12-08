import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;


public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String str = br.readLine();

        char[] arr = str.toCharArray();

        int[] bool = new int[26];
        for (int i = 0; i < 26; i++) {
            bool[i] = -1;
        }

        for (int i = 0; i < arr.length; i++) {
            char ch = arr[i]; // b
            bool[(int)ch - 97] = str.indexOf(ch);
        }

        for (int i : bool) {
            System.out.print(i + " ");
        }

    }
}