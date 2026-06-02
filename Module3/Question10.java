package Module3;

import java.util.Scanner;
import java.util.Random;

public class Question10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        int numberToGuess = rand.nextInt(100) + 1; // 1–100
        int guess = 0;

        System.out.println("Guess the number between 1 and 100:");

        while (guess != numberToGuess) {
            guess = sc.nextInt();
            if (guess < numberToGuess) {
                System.out.println("Too low! Try again.");
            } else if (guess > numberToGuess) {
                System.out.println("Too high! Try again.");
            } else {
                System.out.println("Correct! You guessed the number.");
            }
        }
        sc.close();
    }
}
