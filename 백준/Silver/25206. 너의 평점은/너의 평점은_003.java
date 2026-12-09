import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {

    public static void main(String[] args) throws IOException {
        // avg = sum(학점 x 평점) / 학점 총합

        // 입력 과목명, 학점, 등급 20줄

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        double sum = 0;
        double creditSum = 0;
        for (int i = 0; i < 20; i++) {
            st = new StringTokenizer(br.readLine());
            st.nextToken();
            double credit = Double.parseDouble(st.nextToken());
            String grade = st.nextToken();

            if (grade.equals("P")) {
                continue;
            }
            double score = switch (grade) {
                case "A+" -> 4.5;
                case "A0" -> 4.0;
                case "B+" -> 3.5;
                case "B0" -> 3.0;
                case "C+" -> 2.5;
                case "C0" -> 2.0;
                case "D+" -> 1.5;
                case "D0" -> 1.0;
                default -> 0.0;
            };
            creditSum += credit;
            sum += credit * score;
        }
        System.out.println(sum / creditSum);
    }
}
