import java.util.Scanner;

public class Task4 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String[] questions = {
                "1. Which language is used for Android Development?",
                "2. Who invented Java?",
                "3. Which keyword is used to create an object in Java?",
                "4. Which method is the entry point of a Java program?",
                "5. Which company developed Java?"
        };

        String[][] options = {
                {"A. Python", "B. Java", "C. C", "D. PHP"},
                {"A. Dennis Ritchie", "B. James Gosling", "C. Bjarne Stroustrup", "D. Guido van Rossum"},
                {"A. class", "B. object", "C. new", "D. create"},
                {"A. start()", "B. run()", "C. main()", "D. execute()"},
                {"A. Microsoft", "B. Google", "C. Sun Microsystems", "D. Oracle"}
        };

        char[] answers = {'B', 'B', 'C', 'C', 'C'};

        int score = 0;

        System.out.println("===== QUIZ APPLICATION =====");

        for (int i = 0; i < questions.length; i++) {

            System.out.println("\n" + questions[i]);

            for (int j = 0; j < 4; j++) {
                System.out.println(options[i][j]);
            }

            System.out.println("You have 10 seconds to answer.");
            long startTime = System.currentTimeMillis();

            System.out.print("Enter your answer (A/B/C/D): ");
            char userAnswer = Character.toUpperCase(sc.next().charAt(0));

            long endTime = System.currentTimeMillis();

            if ((endTime - startTime) > 10000) {
                System.out.println("Time Over! Answer not accepted.");
            } else if (userAnswer == answers[i]) {
                System.out.println("Correct!");
                score++;
            } else {
                System.out.println("Wrong! Correct Answer: " + answers[i]);
            }
        }

        System.out.println("\n===== RESULT =====");
        System.out.println("Total Questions : " + questions.length);
        System.out.println("Correct Answers : " + score);
        System.out.println("Incorrect Answers : " + (questions.length - score));
        System.out.println("Final Score : " + score + "/" + questions.length);

        sc.close();
    }
}