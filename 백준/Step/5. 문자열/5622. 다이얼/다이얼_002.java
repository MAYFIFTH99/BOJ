import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {

    /**
     * 전화를 걸고 싶은 번호가 있다면, 숫자를 하나를 누른 다음에 금속 핀이 있는 곳 까지 시계방향으로 돌려야 한다. 숫자를 하나 누르면 다이얼이 처음 위치로 돌아가고, 다음 숫자를 누르려면 다이얼을 처음 위치에서 다시 돌려야 한다.
     *
     * 숫자 1을 걸려면 총 2초가 필요하다. 1보다 큰 수를 거는데 걸리는 시간은 이보다 더 걸리며, 한 칸 옆에 있는 숫자를 걸기 위해선 1초씩 더 걸린다.
     *
     * 상근이의 할머니는 전화 번호를 각 숫자에 해당하는 문자로 외운다. 즉, 어떤 단어를 걸 때, 각 알파벳에 해당하는 숫자를 걸면 된다. 예를 들어, UNUCIC는 868242와 같다.
     *
     * 할머니가 외운 단어가 주어졌을 때, 이 전화를 걸기 위해서 필요한 최소 시간을 구하는 프로그램을 작성하시오.
     */
    public static void main(String[] args) throws IOException {
        int[] arr = new int[26];

        arr[0] = arr[1] = arr[2] = 3; //ABC
        arr[3] = arr[4] = arr[5] = 4; // DEF
        arr[6] = arr[7] = arr[8] = 5; // GHI
        arr[9] = arr[10] = arr[11] = 6;//JKL
        arr[12] = arr[13] = arr[14] = 7; // MNO
        arr[15] = arr[16] = arr[17] = arr[18] = 8; // PQRS
        arr[19] = arr[20] = arr[21] = 9; // TUV
        arr[22] = arr[23] = arr[24] = arr[25] = 10; // WXYZ

        // 첫째 줄에 알파벳 대문자로 이루어진 단어가 주어진다.(입력)
        // 2 <= 단어의 길이 <= 15
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String str  = br.readLine();

        int sum = 0;
        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            int idx = c - 'A';
            sum+=arr[idx];
        }
        System.out.println(sum);

        /**
         * 1 : 2초(default) 공백
         * 2 : ABC
         * 3 : DEF
         * 4 : GHI
         * 5 : JKL
         * 6 : MNO
         * 7 : PQRS
         * 8 : TUV
         * 9 : WXYZ
         * 0 : OPERATOR
         */



    }
}