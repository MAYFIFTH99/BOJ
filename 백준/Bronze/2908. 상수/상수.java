import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;


public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int A = Integer.parseInt(st.nextToken());
        int B = Integer.parseInt(st.nextToken());

        int revA = reverseNum(A);
        int revB = reverseNum(B);

        System.out.println(Math.max(revA, revB));

    }

    public static int reverseNum(int K) {

        //세 자리 정수(0 미포함)
        // 1. 100의 자리 : 100으로 나눈 몫
        // 2. 10의 자리 : 100으로 나눈 나머지를 10으로 나눈 몫
        // 3. 1의 자리 : 10으로 나눈 나머지

        int hundred = K / 100;
        int ten = (K % 100) / 10;
        int one = K % 10;

//        System.out.println(hundred);
//        System.out.println(ten);
//        System.out.println(one);

        // 숫자 3개를 이어 붙이기
        String revK = one + "" + ten + "" + hundred;
        return Integer.parseInt(revK);

    }
}