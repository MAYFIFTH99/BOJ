import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {

    public static int cnt = 0;

    public static void main(String[] args) throws IOException {
        // avg = sum(학점 x 평점) / 학점 총합

        // 입력 과목명, 학점, 등급 20줄

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        double sum = 0;
        double creditSum = 0;
        int cnt = 0;
        for (int i = 0; i < 20; i++) {
            st = new StringTokenizer(br.readLine());
            String title = st.nextToken();
            double credit = Double.parseDouble(st.nextToken());
            String grade = st.nextToken();

            switch(grade){
                case "A+":
                    sum += credit * 4.5;
                    creditSum += credit;
                    break;
                case "A0":
                    sum += credit * 4.0;
                    creditSum += credit;
                    break;
                case "B+":
                    sum += credit * 3.5;
                    creditSum += credit;
                    break;
                case "B0":
                    sum += credit * 3.0;
                    creditSum += credit;
                    break;
                case "C+":
                    sum += credit * 2.5;
                    creditSum += credit;
                    break;
                case "C0":
                    sum += credit * 2.0;
                    creditSum += credit;
                    break;
                case "D+":
                    sum += credit * 1.5;
                    creditSum += credit;
                    break;
                case "D0":
                    sum += credit * 1.0;
                    creditSum += credit;
                    break;
                case "F":
                    sum += credit * 0;
                    creditSum += credit;
                    break;
                case "P":
//                    sum += credit;
                    cnt++;
                    break;
            }

        }
        double result = sum==0?(double)0:(sum / creditSum);
        System.out.println((double)result);
    }
}
