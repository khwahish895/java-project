import java.util.Scanner;

public class OnlineSurvey {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] questions = {
            "How satisfied are you with our service? (1-5)",
            "Would you recommend us to a friend? (yes/no)",
            "Rate our website design (1-5)"
        };
        String[] answers = new String[questions.length];

        System.out.println("----- Online Survey -----");
        for(int i=0; i<questions.length; i++){
            System.out.println(questions[i]);
            answers[i] = sc.nextLine();
        }

        System.out.println("\n--- Survey Results ---");
        for(int i=0; i<questions.length; i++){
            System.out.println(questions[i] + " : " + answers[i]);
        }
        sc.close();
    }
}
