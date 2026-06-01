package StringPrograms;

import java.util.Scanner;

public class ReverseStringManually {

	public static void main(String[] args) 
	{
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the String: ");
		
		String input= sc.nextLine();
		
		String Reverse="";
		
		for(int i = input.length()-1; i>=0; i--)
		{
			Reverse=Reverse+input.charAt(i);
		}
		
		System.out.println(Reverse);
	}

}
