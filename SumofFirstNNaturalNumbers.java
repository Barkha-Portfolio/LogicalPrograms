package logicalPrograms;

import java.util.Scanner;

public class SumofFirstNNaturalNumbers {

	public static void main(String[] args) 
	{
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter the number: ");
		int num=sc.nextInt();
		
		int sum=0;
		
		for(int i=0; i<=num; i++)
		{
			sum=sum+i;
		}
		
		System.out.println("Sum is: "+ sum);
		
		int sumnew=0;
		int j=0;
		
		while(j<=num)
		{
			sumnew=sumnew+j;
			j++;
		}
		System.out.println("Sum is: "+ sumnew);
	}

}
