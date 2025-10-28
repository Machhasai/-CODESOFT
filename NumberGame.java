import java.util.Random;
import java.util.Scanner;

public class NumberGame {

    private static final int MIN_RANGE = 1;
    private static final int MAX_RANGE = 100;
    private static final int MAX_ATTEMPTS = 10;
    private static int totalScore = 0;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean playAgain = true;

        System.out.println("Welcome to the Number Guessing Game!");

        while (playAgain) {
            playGame(scanner);

            // Ask the user if they want to play another round
            System.out.println("\nDo you want to play another round? (yes/no):");
            String response = scanner.next().toLowerCase();
            playAgain = response.equals("yes");
        }

        System.out.println("\nGame Over! Your total score is: " + totalScore + " points.");
        scanner.close();
    }

    private static void playGame(Scanner scanner) {
        Random random = new Random();
        int targetNumber = random.nextInt(MAX_RANGE - MIN_RANGE + 1) + MIN_RANGE;
        int attempts = 0;
        boolean guessedCorrectly = false;

        System.out.println("\n--- New Round ---");
        System.out.println("I have generated a number between " + MIN_RANGE + " and " + MAX_RANGE + ".");
        System.out.println("You have " + MAX_ATTEMPTS + " attempts to guess it.");

        // Loop for guessing attempts
        while (attempts < MAX_ATTEMPTS && !guessedCorrectly) {
            System.out.print("Attempt " + (attempts + 1) + "/" + MAX_ATTEMPTS + ". Enter your guess: ");
            if (scanner.hasNextInt()) {
                int userGuess = scanner.nextInt();
                attempts++;

                // Compare guess and provide feedback
                if (userGuess == targetNumber) {
                    System.out.println("CONGRATULATIONS! You guessed the number " + targetNumber + " correctly!");
                    int roundScore = MAX_ATTEMPTS - attempts + 1; // Score based on fewer attempts
                    totalScore += roundScore;
                    System.out.println("You earned " + roundScore + " points this round.");
                    guessedCorrectly = true;
                } else if (userGuess < targetNumber) {
                    System.out.println("Too LOW. Try again.");
                } else {
                    System.out.println("Too HIGH. Try again.");
                }
            } else {
                System.out.println("Invalid input. Please enter a valid number.");
                scanner.next(); // Consume the invalid input
            }
        }

        if (!guessedCorrectly) {
            System.out.println("\nAttempts exhausted. The number was: " + targetNumber + ".");
            System.out.println("You earned 0 points this round.");
        }
    }
}