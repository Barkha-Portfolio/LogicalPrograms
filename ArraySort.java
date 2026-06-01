package StringPrograms;

import java.util.Arrays;

public class ArraySort {

	public static void main(String[] args) {
		
		        int[] arr = {5, 2, 8, 1, 3};
		        int temp = 0;
		        int length= arr.length;
		        
		        for(int i=0; i< arr.length; i++)
		        {
		        	for(int j=i+1; j< arr.length; j++)
		        	{
		        		
		        		if(arr[i] > arr[j])
		        		{
		        			
		        			temp = arr[i];
		        			arr[i] = arr[j];
		        			arr[j]=temp;
		        		}
		        		
		        	}
		        }
		        
		        
		        System.out.println(Arrays.toString(arr));    
		        
		        System.out.println(arr[length-2]);

		      for(int value: arr)
		      {
		    	  System.out.print(value+" ");
		      }
	}
	


}
