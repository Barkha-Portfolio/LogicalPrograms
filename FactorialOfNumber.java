package logicalPrograms;

import java.util.Scanner;

public class FactorialOfNumber {

	public static void main(String[] args) 
	{
		
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter the no of terms should be printed: ");		
		int n=sc.nextInt();
		
		
		int sum=1;
		
		while(n >=1)
		{
			sum=sum*n;
			n--;
		}
		
		System.out.println(sum);
		
		Scanner sc1= new Scanner(System.in);
		System.out.println("Enter the no of terms should be printed: ");		
		int n1=sc1.nextInt();
		
		int factorial=1;
		for(int j=1; j<=n1;j++)
		{
			factorial= factorial*j;
		}
		System.out.println(factorial);
	}

}
