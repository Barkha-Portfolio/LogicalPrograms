package StringPrograms;

import java.util.Scanner;

public class PalindromeCheck {

	public static void main(String[] args) 
	{
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the String: ");
		
		String input = sc.nextLine();
		
		String reverse= new StringBuilder(input).reverse().toString();
		
		if(reverse.equals(input))
		{
			System.out.println("String is Palindrome");
		}
		else
		{
			System.out.println("String is not a Palindrome");
		}

	}

}
