import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int score = sc.nextInt();
        char credit =
                switch (score / 10) {
                    case 9,10 -> 'A';
                    case 8 -> 'B';
                    case 7 -> 'C';
                    case 6 -> 'D';
                    default -> 'F';
                };

        System.out.println(credit);
    }

}
