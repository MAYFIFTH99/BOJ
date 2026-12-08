import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;

public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String word = br.readLine();
        String lowerCase = word.toLowerCase();

        char[] array = lowerCase.toCharArray();
        // m i s s i s s i p i

        // 26개 배열에 원소 위치에 따른 인덱스에 +1 씩 증가
        int[] alpha = new int[26];

        for (int i = 0; i < array.length; i++) {
            alpha[array[i] - 'a']++;
        }


        int length = alpha.length;

        int max = alpha[0];
        int idx = 0;
        for (int i = 1; i < alpha.length; i++) {
            if (alpha[i] > max) {
                max = alpha[i];
                idx = i;
            }
        }
        Arrays.sort(alpha);
        if (alpha[length - 1] == alpha[length - 2]) {
            System.out.println("?");
        } else {
            // 25 -> Z로 표기해야 함 a = 0 z = 25
            System.out.println((char) ('A' + idx));
        }
    }

}
