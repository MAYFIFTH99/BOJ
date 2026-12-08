import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String word  = br.readLine();

        StringBuilder sb = new StringBuilder(word);
        String revWord = sb.reverse().toString();

        System.out.println(word.equals(revWord) ? 1 : 0);
    }

}
