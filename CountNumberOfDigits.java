package logicalPrograms;

import java.util.Scanner;

public class CountNumberOfDigits {

    public static void main(String[] args) 
    {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number");
        int num = sc.nextInt();
        
        int count =0;
        
        if(num == 0)
        {
        	System.out.println("Count of digits:"+1);
        }
        else
        {
        	while(num != 0)
        	{
        		num= num/10;
        		count++;
        	}
        	System.out.println("Count of digits:"+count);
            
        }
    	
    	
    }
}