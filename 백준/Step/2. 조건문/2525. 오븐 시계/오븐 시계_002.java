import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;


/**
 * 문제
적당한 양의 오리 훈제 재료를 인공지능 오븐에 넣으면 된다. 그러면 인공지능 오븐은 오븐구이가 끝나는 시간을 분 단위로 자동적으로 계산한다.
 *
 * 또한, KOI 전자의 인공지능 오븐 앞면에는 사용자에게 훈제오리구이 요리가 끝나는 시각을 알려 주는 디지털 시계가 있다.
 *
 * 훈제오리구이를 시작하는 시각과 오븐구이를 하는 데 필요한 시간이 분단위로 주어졌을 때, 오븐구이가 끝나는 시각을 계산하는 프로그램을 작성하시오.
 *
 * 입력
 * 첫째 줄에는 현재 시각이 나온다. 현재 시각은 시 A (0 ≤ A ≤ 23) 와 분 B (0 ≤ B ≤ 59)가 정수로 빈칸을 사이에 두고 순서대로 주어진다.
 * 두 번째 줄에는 요리하는 데 필요한 시간 C (0 ≤ C ≤ 1,000)가 분 단위로 주어진다.
 *
 * 출력
 * 첫째 줄에 종료되는 시각의 시와 분을 공백을 사이에 두고 출력한다.
 * (단, 시는 0부터 23까지의 정수, 분은 0부터 59까지의 정수이다. 디지털 시계는 23시 59분에서 1분이 지나면 0시 0분이 된다.)
 *
 * 14 30, 20 -> 14 50 / 17 40, 80 -> 19 0 / 23 48 , 25 -> 0 13
 */
public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        StringTokenizer st = new StringTokenizer(br.readLine());
        // H : 시, M : 분
        int H = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());

        st = new StringTokenizer(br.readLine());

        // K : 소요시간으로, 0~1000 사이의 값을 갖는다.
        int K = Integer.parseInt(st.nextToken());

        // -> K를 60으로 나눠서 몫과 나머지를 구하고, 이를 H,M에 모두 더한 뒤 각각을 24와 60으로 나눈 나머지 값으로 유지하면?

        int addH = K / 60;
        int addM = K % 60; // M + addM >= 60 인 경우에는 H에 1을 더 더해줘야 함.

        int resH;

        if (M + addM >= 60) {
            resH = (H + addH + 1) % 24;
        } else {
            resH = (H + addH) % 24;
        }

        int resM = (M + addM) % 60;

        System.out.println(resH + " " + resM);
    }
}