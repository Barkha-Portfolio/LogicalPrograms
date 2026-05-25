package logicalPrograms;

import java.util.Scanner;

public class Positive_NegativeOrZero {

	public static void main(String[] args) 
	{
		
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter the number: ");		
		int n=sc.nextInt();
		
		if(n<0)
		{
			System.out.println("Number is Negative");
		}
		else if(n== 0)
		{
			System.out.println("Number is 0");
		}
		else
		{
			System.out.println("Number is Positive");
		}
		
	}

}
