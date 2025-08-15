package in;

import java.util.Random;
import java.util.Scanner;

public class game {
	    public static void main(String[] args) {
	        Scanner scanner = new Scanner(System.in);
	        Random random = new Random();
	        
	        int targetNumber = random.nextInt(100) + 1; // 1 to 100
	        int guess;
	        int attempts = 0;
	        int maxAttempts = 5;

	        System.out.println("🎯 Welcome to the Number Guessing Game!");
	        System.out.println("Guess a number between 1 and 100");
	        System.out.println("You have " + maxAttempts + " attempts.\n");

	        while (attempts < maxAttempts) {
	            System.out.print("Enter your guess: ");
	            guess = scanner.nextInt();
	            attempts++;

	            if (guess == targetNumber) {
	                System.out.println("🎉 Correct! You guessed the number in " + attempts + " attempts.");
	                System.out.println("🏆 Your Score: " + (100 - (attempts - 1) * 20));
	                break;
	            } else if (guess < targetNumber) {
	                System.out.println("Too low! Try again.\n");
	            } else {
	                System.out.println("Too high! Try again.\n");
	            }
	        }

	        if (attempts == maxAttempts) {
	            System.out.println("😢 You've used all attempts. The number was: " + targetNumber);
	            System.out.println("Better luck next time!");
	        }

	        scanner.close();
	    }
}
