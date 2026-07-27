import java.util.Random;
import java.util.Scanner;

public class Task1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        int totalScore = 0;
        int roundsWon = 0;
        char playAgain;

        do {
            int number = random.nextInt(100) + 1; // Random number 1-100
            int maxAttempts = 10;
            boolean guessed = false;

            System.out.println("\n===== Number Guessing Game =====");
            System.out.println("Guess a number between 1 and 100");
            System.out.println("You have " + maxAttempts + " attempts.");

            for (int attempt = 1; attempt <= maxAttempts; attempt++) {
                System.out.print("Attempt " + attempt + ": Enter your guess: ");
                int guess = sc.nextInt();

                if (guess == number) {
                    System.out.println(" Congratulations! You guessed the correct number.");
                    guessed = true;

                    int score = (maxAttempts - attempt + 1) * 10;
                    totalScore += score;
                    roundsWon++;

                    System.out.println("Score for this round: " + score);
                    break;
                } else if (guess < number) {
                    System.out.println(" Too Low!");
                } else {
                    System.out.println(" Too High!");
                }
            }

            if (!guessed) {
                System.out.println(" Game Over! You've used all attempts.");
                System.out.println("The correct number was: " + number);
            }

            System.out.println("\nTotal Score: " + totalScore);
            System.out.println("Rounds Won: " + roundsWon);

            System.out.print("\nDo you want to play again? (Y/N): ");
            playAgain = sc.next().charAt(0);

        } while (playAgain == 'Y' || playAgain == 'y');

        System.out.println("\nThanks for playing!");
        System.out.println("Final Score: " + totalScore);
        System.out.println("Total Rounds Won: " + roundsWon);

        sc.close();
    }
}