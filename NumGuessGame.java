/*  Author : Naveen 
    Date : 12 Nov 2025

    Number guessing game by using do while loop in java.
*/

import java.util.Random;
import java.util.Scanner;

public class NumGuessGame
{
    public static void main(String[] args)
    {
        Random random = new Random();
        Scanner scanner = new Scanner(System.in);

        int number;
        int guess;
        int min = 1;
        int max = 100;
        int attempt = 0 ;

        number = random.nextInt(min,max+1);

        System.out.println(" NUMBER GUESSING GAME ");
        do
        {
        System.out.printf("Guess a number between %d - %d : ",min,max);
        guess = getValidInt(scanner);


        if(guess < number)
        {
            System.out.println("Too LOW ! Try again ");
        }
        else if (guess > number)
        {
            System.out.println("Too HIGH ! Try again ");
        }
        else
        {
            System.out.println("You won the game !");
        }
        attempt++;
        }
        while (guess != number);

        System.out.printf("Attempts = %d",attempt);
        scanner.close();
    }
    static int getValidInt(Scanner scanner)
    {
        while (true)
        {
            String input = scanner.nextLine();
        
            if(input.isEmpty())
            {
                System.out.print("Input can't be empty, please Enter a number : ");
                continue;
            }
            try
            {
                return Integer.parseInt(input);
            }
            catch (NumberFormatException e)
            {
                System.out.print("Invalid number, please Enter a number : ");
            }   
        }

    }
}