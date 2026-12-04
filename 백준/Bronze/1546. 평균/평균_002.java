import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;


public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(br.readLine());

        StringTokenizer st = new StringTokenizer(br.readLine());

        int length = st.countTokens();

        double[] arr = new double[length];

        int max = 0;

        for (int i = 0; i < length; i++) {
            int input = Integer.parseInt(st.nextToken());
            arr[i] = input;
            if (input > max) {
                max = input;
            }
        }

        for (int i = 0; i < length; i++) {
            arr[i] = (arr[i] / max) * 100;
        }

        double sum = 0;

        for (double i : arr) {
            sum += i;
        }

        System.out.println(sum/length);

    }
}