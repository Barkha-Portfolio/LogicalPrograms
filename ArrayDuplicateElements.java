
package StringPrograms;

public class ArrayDuplicateElements {

	public static void main(String[] args) 
	{
		int [] arr = {1,4,6,3,6,7,9,2,3,1};
		
		
		
		for(int i = 0; i < arr.length; i++)
		{
			for(int j =i+1; j < arr.length; j++)
			{
				if(arr[i] == arr[j])
				{
					System.out.println(arr[i]);
					break;
				}
			}
		}

	}

}
