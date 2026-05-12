package Q11;


import java.util.Scanner;
import java.util.Random;

public class Q11 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        // Generate random number between 1 and 100
        int randomNumber = random.nextInt(100) + 1;

        int guess;

        System.out.println("Guess the number between 1 and 100");
        // Loop until correct guess
        do {
            System.out.print("Enter your guess: ");
            guess = scanner.nextInt();

            if (guess > randomNumber) {
                System.out.println("Lower!");
            }
            else if (guess < randomNumber) {
                System.out.println("Higher!");
            }
            else {
                System.out.println("Correct! You guessed the number.");
            }

        } while (guess != randomNumber);

    }
}
