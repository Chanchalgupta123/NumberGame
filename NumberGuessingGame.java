import java.util.Random;
import java.util.Scanner;

public class NumberGuessingGame {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        int totalRounds = 0;
        int roundsWon = 0;

        boolean playAgain = true;

        System.out.println("===== NUMBER GUESSING GAME =====");

        while (playAgain) {

            totalRounds++;

            int secretNumber = random.nextInt(100) + 1; // 1 to 100
            int attemptsLeft = 7; // Attempt limit per round
            boolean guessedCorrectly = false;

            System.out.println("\nRound " + totalRounds);
            System.out.println("I have selected a number between 1 and 100.");
            System.out.println("You have " + attemptsLeft + " attempts to guess it.");

            // ---- Guessing Loop ----
            while (attemptsLeft > 0) {

                System.out.print("Enter your guess: ");

                // Input validation
                if (!scanner.hasNextInt()) {
                    System.out.println("Invalid input. Please enter a number.");
                    scanner.next(); // clear wrong input
                    continue;
                }

                int guess = scanner.nextInt();
                attemptsLeft--;

                // ---- Comparison & Feedback ----
                if (guess == secretNumber) {
                    System.out.println("✅ Correct! You guessed the number.");
                    System.out.println("Attempts used: " + (7 - attemptsLeft));
                    guessedCorrectly = true;
                    roundsWon++;
                    break;
                }
                else if (guess > secretNumber) {
                    System.out.println("📉 Too high!");
                }
                else {
                    System.out.println("📈 Too low!");
                }

                if (attemptsLeft > 0) {
                    System.out.println("Attempts left: " + attemptsLeft);
                }
            }

            if (!guessedCorrectly) {
                System.out.println("❌ You ran out of attempts.");
                System.out.println("The correct number was: " + secretNumber);
            }

            // ---- Play Again Option ----
            System.out.print("\nDo you want to play another round? (yes/no): ");
            String choice = scanner.next().toLowerCase();

            if (!choice.equals("yes")) {
                playAgain = false;
            }
        }

        // ---- Score Display ----
        System.out.println("\n===== GAME OVER =====");
        System.out.println("Total Rounds Played : " + totalRounds);
        System.out.println("Rounds Won          : " + roundsWon);
        System.out.println("Score                : " + (roundsWon * 10) + " points");

        System.out.println("Thank you for playing!");
        scanner.close();
    }
}

