import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {

    public static void main(String[] args) throws IOException {

        char[][] arr = new char[15][15];

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        for (int i = 0; i < 5; i++) {
            st = new StringTokenizer(br.readLine());
            String line = st.nextToken();
            char[] charArray = line.toCharArray();
            for (int j = 0; j < charArray.length; j++) {
                arr[i][j] = charArray[j];
            }
        }

        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < 15; i++) {
            for (int j = 0; j < 5; j++) {
                // 00 10 20 30 40 / 01 11 21 31 41 / 02 12 22

                if (arr[j][i] != '\u0000') {
                    sb.append(arr[j][i]);
                }
            }
        }
        System.out.println(sb);
    }

}
