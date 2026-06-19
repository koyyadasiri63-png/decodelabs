import java.util.Random;
import java.util.Scanner;

class project1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        int totalRounds = 0;
        int totalScore = 0;
        String playAgain;

        System.out.println("Number Guessing Game");
        System.out.println("Guess the random number between 1 and 100.");

        do {
            int secretNumber = random.nextInt(100) + 1;
            int attemptsLeft = 7;
            int attemptsUsed = 0;
            boolean guessedCorrectly = false;

            totalRounds++;
            System.out.println("\nRound " + totalRounds);

            while (attemptsLeft > 0) {
                System.out.print("Enter your guess: ");
                int guess = scanner.nextInt();

                attemptsUsed++;
                attemptsLeft--;

                if (guess == secretNumber) {
                    guessedCorrectly = true;
                    int roundScore = attemptsLeft + 1;
                    totalScore += roundScore;

                    System.out.println("Correct! You guessed the number in " + attemptsUsed + " attempts.");
                    System.out.println("Round score: " + roundScore);
                    break;
                } else if (guess > secretNumber) {
                    System.out.println("Too high!");
                } else {
                    System.out.println("Too low!");
                }

                if (attemptsLeft > 0) {
                    System.out.println("Attempts left: " + attemptsLeft);
                }
            }

            if (!guessedCorrectly) {
                System.out.println("You are out of attempts.");
                System.out.println("The correct number was: " + secretNumber);
            }

            System.out.print("\nDo you want to play another round? (yes/no): ");
            playAgain = scanner.next();
        } while (playAgain.equalsIgnoreCase("yes"));

        System.out.println("\nGame Over!");
        System.out.println("Rounds played: " + totalRounds);
        System.out.println("Final score: " + totalScore);

        scanner.close();
    }
}
