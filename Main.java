import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        String[] questions = {
                "Ile lat ma Zbychu?",
                "KIedy powstała polska??",
                "Czy alkoholizm jest problemem?",

        };
        String[] correctAnswers = {
                "47",
                "700",
                "tak",

        };
        int points = 0;
        for (int i = 0; i < questions.length; i++) {
            System.out.println(questions[i]);
            String answers = scanner.nextLine();
            if (answers.equalsIgnoreCase(correctAnswers[i])) {
                points++;
            }
        }

        System.out.println(points);
        scanner.close();
    }
}