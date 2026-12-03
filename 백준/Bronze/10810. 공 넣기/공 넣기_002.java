import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;


public class Main {

    public static void main(String[] args) throws IOException {
        // N개의 바구니
        // 1~N번

        //1~N 번 번호 공

        //가장 처음 바구니에는 공이 들어있지 않으며, 바구니에는 공을 1개만 넣을 수 있다.

        //M번 공을 넣을건데, 한번 넣을 때 범위를 정하고, 같은 번호의 공만 넣는다.
        //만약 이미 공이 들어 있다면 그 공을 빼고 새로 공을 넣는다.
        // 공을 넣는 바구니는 연속되어 있어야 한다.

        //Q. 공을 어떻게 넣을지 주어졌을 때, M번 공을 넣은 이후에 각 바구니에 어떤 공이 들어있는지 구하기

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N  = Integer.parseInt(st.nextToken());
        int M  = Integer.parseInt(st.nextToken());

        int[] arr = new int[N+1];

        for (int t = 0; t < M; t++) {
            st = new StringTokenizer(br.readLine());
            int i = Integer.parseInt(st.nextToken());
            int j = Integer.parseInt(st.nextToken());
            int k = Integer.parseInt(st.nextToken());
            for (int l = i; l <= j; l++) {
                arr[l] = k;
            }

        }
        for (int i = 1; i <= N; i++) {
            System.out.print(arr[i]+" ");
        }
    }
}