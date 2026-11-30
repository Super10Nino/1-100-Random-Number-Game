import java.util.Random;
import java.util.Scanner;

public class Main {
	public static void main(String[] args) {

		// Declaring all variables needed.
		Random randomNumber = new Random(); // New object for randomizer.
		boolean check = true;
		int gameQuit = 0;
		int enteredNumber = 0;
		int count = 0;
		Scanner numberInput = new Scanner(System.in);
		Scanner difficultySelect = new Scanner(System.in);
		Scanner playAgain = new Scanner(System.in);
		int limit = 0;
		int number = 0;

		while (gameQuit != 2) 
			// Kinda sloppy but it's what I came up with.
			// Runs the entire code within this while loop, except the constructs and initializations.
		{
			System.out.println("Select your difficulty.");
			System.out.println("EASY \nMEDIUM \nHARD");

			String difficulty = difficultySelect.nextLine();

			while (number == 0) 
				// This while loop creates the number depending on difficulty chosen. 
				// If there is invalid input on either then it'll prompt with a try again message.
			{
				if (difficulty.equalsIgnoreCase("EASY")) 
				{
					number = randomNumber.nextInt(50) + 1;
					limit = 50;
					System.out.println("Type a number from 1-50!");
				}

				else if (difficulty.equalsIgnoreCase("MEDIUM")) 
				{
					number = randomNumber.nextInt(100) + 1;
					limit = 100;
					System.out.println("Type a number from 1-100!");
				}

				else if (difficulty.equalsIgnoreCase("HARD")) 
				{
					number = randomNumber.nextInt(500) + 1;
					limit = 500;
					System.out.println("Type a number from 1-500!");
				} 
				else if (difficulty.equalsIgnoreCase("Secret")) 
					// Secret difficulty if you beat Hard mode (A joke difficulty).
				{
					number = randomNumber.nextInt(1000000000) + 1;
					limit = 1000000000;
					System.out.println("Type a number from 1-1000000000!");
				} 
				else 
				{
					System.out.println("Please select a valid difficulty.");
					difficulty = difficultySelect.nextLine();
				}
				// System.out.println(number); 
				// Was used for testing so that I wouldn't have to guess 
				// the number when I needed to test errors and fix bugs.
			}
			String enteredNumberString = numberInput.nextLine();

			// Try and catch block in case the entered number is NOT a number.
			// Sets check to false if there is no number and repeats while loop.
			try {
				enteredNumber = Integer.parseInt(enteredNumberString);
			} 
			catch (NumberFormatException e) 
			{
				check = false;
			}

			while (enteredNumber != number) 
				// Repeats until correct number is guessed and telling you if it's too high ot too low.
				// Has a try again message that does not count towards your guess count.
			{
				if ((enteredNumber > limit || enteredNumber < 1) || check == false) 
				{
					System.out.println("Invalid guess! Try again.");
				} 
				else if (enteredNumber > number && check == true) 
				{
					count++;
					System.out.println("Too high! Try again.");
				} 
				else if (enteredNumber < number && check == true) 
				{
					count++;
					System.out.println("Too low! Try again");
				}
				enteredNumberString = numberInput.nextLine();
				check = true;

				try 
					// Another try and catch block to catch non ints so an error doesn't occur.
				{
					enteredNumber = Integer.parseInt(enteredNumberString);
				} 
				catch (NumberFormatException e) 
				{
					check = false;
				}
			}

			System.out.println("You won! It took you " + (count + 1) + " attempts. Good job!"); 
			// Win message.

			if (difficulty.equalsIgnoreCase("Hard")) 
				// If you beat hard then you get a hint that a secret mode exists.
			{
				System.out.println("---------------------------------");
				System.out.println("You beat hard difficulty... Try SECRET difficulty.");
			}

			System.out.println("Play again?");
			// Play again message. Repeats entire while loop is "YES" is inputted.
			System.out.println("YES");
			System.out.println("NO");
			String gameQuitInput = playAgain.nextLine();

			while (gameQuit == 1 || gameQuit == 0) 
				// Kinda sloppy again but the code worked and I'm scared of breaking it.
			{
				if (gameQuitInput.equalsIgnoreCase("NO")) 
				{
					gameQuit = 2;
					System.out.println("Thanks for playing!");
					break;
					// Breaks the loop so that the code breaks and sets gameQuit to 2
					// so that the outermost while loop stops running.
				} 
				else if (gameQuitInput.equalsIgnoreCase("YES")) 
				{
					gameQuit = 3;
					number = 0;
					// To reset number for another go.
					// Simple bug fix made on the third iteration of uploading this code.
				} 
				else 
				{
					System.out.println("Please select a valid option");
					System.out.println("YES");
					System.out.println("NO");
					gameQuitInput = playAgain.nextLine();
				}
			}
		}
	}
}
