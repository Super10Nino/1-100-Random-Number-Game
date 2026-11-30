import java.util.Random;
import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		
		Random randomNumber = new Random();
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
		{
			System.out.println("Select your difficulty.");
			System.out.println("EASY \nMEDIUM \nHARD");

			String difficulty = difficultySelect.nextLine();

			while (number == 0) 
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
				System.out.println(number);
			}
			String enteredNumberString = numberInput.nextLine();

			try {
				enteredNumber = Integer.parseInt(enteredNumberString);
			} 
			catch (NumberFormatException e) 
			{
				check = false;
			}

			while (enteredNumber != number) 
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
				{
					enteredNumber = Integer.parseInt(enteredNumberString);
				} 
				catch (NumberFormatException e) 
				{
					check = false;
				}
			}

			System.out.println("You won! It took you " + (count + 1) + " attempts. Good job!");

			if (difficulty.equalsIgnoreCase("Hard")) 
			{
				System.out.println("---------------------------------");
				System.out.println("You beat hard difficulty... Try SECRET difficulty.");
			}

			System.out.println("Play again?");
			System.out.println("YES");
			System.out.println("NO");
			String gameQuitInput = playAgain.nextLine();

			while (gameQuit == 1 || gameQuit == 0) 
			{
				if (gameQuitInput.equalsIgnoreCase("NO")) 
				{
					gameQuit = 2;
					System.out.println("Thanks for playing!");
					break;
				} 
				else if (gameQuitInput.equalsIgnoreCase("YES")) 
				{
					gameQuit = 3;
				} 
				else 
				{
					System.out.println("Please select a valid option");
					gameQuitInput = playAgain.nextLine();
				}
			}
		}
	}
}