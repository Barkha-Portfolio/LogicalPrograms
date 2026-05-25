package logicalPrograms;

import java.util.Scanner;

public class PrintNumbersfrom1toN {

	public static void main(String[] args) 
	{
		
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter the number: ");		
		int n=sc.nextInt();
		
		int i=1;
		
		while(i<=n)
		{
			System.out.print(i+" ");
			i++;
		}

		System.out.println();
		
		for(int j=1; j<=n ; j++)
		{
			System.out.print(j+" ");
		}
	}

}
