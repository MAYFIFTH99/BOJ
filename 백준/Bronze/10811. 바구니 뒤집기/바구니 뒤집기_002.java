import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;


public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());

        int[] bascket = new int[N+1];
        
        //1~N 초기화
        for (int i = 1; i <= N; i++) {
            bascket[i] = i;
        }
        
        for (int k = 0; k < M; k++) { // M개의 줄
            st = new StringTokenizer(br.readLine());
            int i = Integer.parseInt(st.nextToken());
            int j = Integer.parseInt(st.nextToken());
            while (i < j) { // i: start j : end
                int temp = bascket[i];
                bascket[i] = bascket[j];
                bascket[j] = temp;

                i++;
                j--;
            }
        }
        for (int i = 1; i <= N; i++) {
            System.out.print(bascket[i]+" ");
        }
    }
}