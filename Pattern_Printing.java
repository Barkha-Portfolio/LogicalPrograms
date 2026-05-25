package logicalPrograms;

public class Pattern_Printing {

	public static void main(String[] args) 
	{
		//Pattern 1
		for(int i=1; i<=5;i++)
		{
			for(int j=1; j<=i;j++)
			{
				System.out.print("* ");
			}
			
			System.out.println();
		}
		
		System.out.println();
		System.out.println();
		
		//Pattern 2
		
		for(int a=5; a>=1; a-- )
		{
			for(int b=1; b<=a; b++)
			{
				System.out.print("* ");
			}
			System.out.println();
		}
		
	}

}
