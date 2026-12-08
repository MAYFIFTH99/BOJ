import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;


public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int T = Integer.parseInt(br.readLine());

        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < T; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int N = Integer.parseInt(st.nextToken());
            String str =  st.nextToken();
            char[] charArray = str.toCharArray(); // / H T P
            int length = charArray.length; // 4

            for (int j = 0; j < length; j++) {
                for (int k = 0; k < N; k++) {
                    sb.append(charArray[j]);
                }
            }
            sb.append('\n');
            
        }
        System.out.println(sb);

    }
}