import java.util.Scanner;
import java.util.Random;

public class GuessNumber {
    public static void main(String[] args) {
        Random rand = new Random();
        int targetNumber = rand.nextInt(101); // 0 to 100 inclusive
        Scanner scanner = new Scanner(System.in);
        int guess = -1;

        System.out.println("Guess a number between 0 and 100");

        while (guess != targetNumber) {
            System.out.print("Enter your guess: ");
            guess = scanner.nextInt();

            if (guess < targetNumber) {
                System.out.println("Too low!");
            } else if (guess > targetNumber) {
                System.out.println("Too high!");
            } else {
                System.out.println("Congrats! You guessed the number!");
            }
        }
        scanner.close();
    }
}
