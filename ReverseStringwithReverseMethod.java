package StringPrograms;

import java.util.Scanner;

public class ReverseStringwithReverseMethod {

	public static void main(String[] args) 
	{
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the String: ");
		
		String input = sc.nextLine();
		
		String Reverse= new StringBuilder(input).reverse().toString();
		
		System.out.println(Reverse);
		

	}

}
