import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {

    public static int cnt = 0;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int N = Integer.parseInt(br.readLine());

        for (int i = 0; i < N; i++) {
            String word = br.readLine();
            isGroup(word);
        }

        System.out.println(cnt);
    }

    /// 연속해서 나오거나, 한번만 나오거나.
    /// ABA -> 0개 현재위치 -> 한칸 뒤가 같은 경우 다음
    /// 한칸뒤가 다른데 그 이후에 또 등장하면 탈락 그런게 없다면 통과
    static public void isGroup(String word) {
        char[] array = word.toCharArray();

        int start = 0;
        int end = 1;
        while (end < array.length) {
            if (array[start] == array[end]) {
                start++;
                end++;
            } else {
                for (int i = end; i < array.length; i++) {
                    if (array[start] == array[i]) {
                        return;
                    }
                }
                start++;
                end++;
            }
        }

        cnt++;
    }

}
