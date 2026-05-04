import java.io.*;
import java.util.Random;
import java.util.Scanner;

/*
 * ---------------------------------------------------------------
 *  Number Guessing Challenge :)
 *  Author: priya dharshini(Intern Project)
 *  Date: April 2026
 *  Description:
 *     A fun interactive guessing game that includes difficulty levels,
 *     scoring system, multiple rounds, and persistent high-score tracking.
 * ---------------------------------------------------------------
 */

public class NumberGuessingChallenge {

    private static final String HIGHSCORE_FILE = "highscore.txt";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        int totalScore = 0;

        System.out.println("\n*** WELCOME TO THE NUMBER GUESSING CHALLENGE ***");
        System.out.println("-------------------------------------------------");
        System.out.println("You'll get points based on accuracy and difficulty.\n");

        String playerName;
        System.out.print("Enter your name: ");
        playerName = scanner.nextLine().trim();

        boolean playAgain;
        do {
            // Step 1: Choose difficulty
            int upperLimit = chooseDifficulty(scanner);

            int numberToGuess = random.nextInt(upperLimit) + 1;
            int maxAttempts = determineAttempts(upperLimit);
            int attempts = 0;
            boolean isGuessed = false;

            System.out.println("\nAlright " + playerName + ", I've chosen a number between 1 and " + upperLimit + ".");
            System.out.println("Let;s see if your intuition works today! You get " + maxAttempts + " attempts.\n");

            while (attempts < maxAttempts) {
                System.out.print(" Enter your guess: ");
                int guess;

                // Input validation
                if (!scanner.hasNextInt()) {
                    System.out.println(" Please enter a valid number.");
                    scanner.next(); // clear invalid input
                    continue;
                }

                guess = scanner.nextInt();
                attempts++;

                if (guess == numberToGuess) {
                    System.out.println(" Brilliant! You nailed it in " + attempts + " attempts!");
                    int roundScore = calculateScore(upperLimit, maxAttempts, attempts);
                    totalScore += roundScore;
                    System.out.println(" Round Score: " + roundScore + " | Total Score: " + totalScore);
                    isGuessed = true;
                    break;
                } else if (guess < numberToGuess) {
                    System.out.println(" Too low! Try aiming higher.");
                } else {
                    System.out.println(" Too high! Maybe go a bit lower.");
                }

                System.out.println("Attempts left: " + (maxAttempts - attempts));
            }

            if (!isGuessed) {
                System.out.println(" Out of attempts! The correct number was: " + numberToGuess);
            }

            // Update high score if necessary
            updateHighScore(playerName, totalScore);

            // Ask for replay
            System.out.print("\nDo you want to challenge yourself again? (yes/no): ");
            playAgain = scanner.next().equalsIgnoreCase("yes");

        } while (playAgain);

        System.out.println("\n Thanks for playing, " + playerName + "! Your final total score: " + totalScore);
        displayHighScore();

        scanner.close();
    }

    // Function to choose difficulty
    private static int chooseDifficulty(Scanner scanner) {
        System.out.println("\nSelect Difficulty Level:");
        System.out.println("1. Easy (1-50)");
        System.out.println("2. Medium (1-100)");
        System.out.println("3. Hard (1-200)");
        System.out.print("Enter your choice (1/2/3): ");

        int choice = scanner.nextInt();
        switch (choice) {
            case 1:
                return 50;
            case 3:
                return 200;
            default:
                return 100;
        }
    }

    // Function to determine attempts based on range
    private static int determineAttempts(int limit) {
        if (limit <= 50) return 8;
        if (limit <= 100) return 7;
        return 6; // harder → fewer attempts
    }

    // Function to calculate score
    private static int calculateScore(int range, int maxAttempts, int usedAttempts) {
        int base = (range / 10);
        return (maxAttempts - usedAttempts + 1) * base;
    }

    // Function to read and update high score file
    private static void updateHighScore(String name, int score) {
        try {
            File file = new File(HIGHSCORE_FILE);
            int existingHighScore = 0;
            String existingPlayer = "No One";

            if (file.exists()) {
                BufferedReader reader = new BufferedReader(new FileReader(file));
                existingPlayer = reader.readLine();
                existingHighScore = Integer.parseInt(reader.readLine());
                reader.close();
            }

            if (score > existingHighScore) {
                BufferedWriter writer = new BufferedWriter(new FileWriter(file));
                writer.write(name + "\n" + score);
                writer.close();
                System.out.println(" NEW HIGH SCORE ACHIEVED by " + name + "!");
            }

        } catch (IOException e) {
            System.out.println(" Error updating high score: " + e.getMessage());
        }
    }

    // Function to display stored high score
    private static void displayHighScore() {
        try {
            File file = new File(HIGHSCORE_FILE);
            if (file.exists()) {
                BufferedReader reader = new BufferedReader(new FileReader(file));
                String name = reader.readLine();
                int score = Integer.parseInt(reader.readLine());
                reader.close();
                System.out.println("\n CURRENT HIGH SCORE: " + score + " by " + name);
            } else {
                System.out.println("\n No high scores yet. Be the first to set one!");
            }
        } catch (IOException e) {
            System.out.println(" Unable to read high score file.");
        }
    }
}
