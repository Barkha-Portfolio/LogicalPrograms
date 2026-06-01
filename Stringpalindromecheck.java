package Test;

import java.util.Scanner;

public class Stringpalindromecheck {

	public static void main(String[] args) 
	{
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the string: ");
		
		String input = sc.nextLine();
		
		String Reversed = new StringBuilder(input).reverse().toString();
		
		if(input.equals(Reversed))
		{
			System.out.println("Palindrom");
		}
		else
		{
			System.out.println("Not Palindrom");
		}

	}

}
