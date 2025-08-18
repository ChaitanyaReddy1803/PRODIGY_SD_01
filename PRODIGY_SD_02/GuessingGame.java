import java.util.Random;
import java.util.Scanner;

public class GuessingGame {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        boolean playAgain = true;

        System.out.println("Welcome to the Guessing Game!");

        while (playAgain) {
            // Choose difficulty
            System.out.println("\nChoose Difficulty Level:");
            System.out.println("1. Easy (1–50)");
            System.out.println("2. Medium (1–100)");
            System.out.println("3. Hard (1–500)");
            System.out.print("Enter choice (1/2/3): ");
            int choice = scanner.nextInt();

            int maxRange;
            switch (choice) {
                case 1: maxRange = 50; break;
                case 2: maxRange = 100; break;
                case 3: maxRange = 500; break;
                default:
                    System.out.println("Invalid choice! Defaulting to Medium.");
                    maxRange = 100;
            }

            int numberToGuess = random.nextInt(maxRange) + 1;
            int attempts = 0;
            int guess = 0;

            System.out.println("\nI picked a number between 1 and " + maxRange + ".");
            System.out.println("Try to guess it!");

            // Gameplay loop
            while (guess != numberToGuess) {
                System.out.print("Enter your guess: ");
                guess = scanner.nextInt();
                attempts++;

                if (guess < numberToGuess) {
                    System.out.println("Too low! Try again.");
                } else if (guess > numberToGuess) {
                    System.out.println("Too high! Try again.");
                } else {
                    System.out.println("\nCorrect! The number was " + numberToGuess);
                    System.out.println("You guessed it in " + attempts + " attempts.");

                    // Scoring system
                    if (attempts <= 3) {
                        System.out.println("Excellent! You are a guessing master!");
                    } else if (attempts <= 7) {
                        System.out.println("Good job!");
                    } else {
                        System.out.println("You got it, but you can improve!");
                    }
                }
            }

            // Replay option
            System.out.print("\nDo you want to play again? (yes/no): ");
            String response = scanner.next().toLowerCase();
            playAgain = response.equals("yes");
        }

        System.out.println("\nThanks for playing the Guessing Game. Goodbye!");
        scanner.close();
    }
}
