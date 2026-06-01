package Test;

public class Duplicatedinarry {

	public static void main(String[] args) 
	{
		int [] input = {2,5,3,7,8,11,34,5,3,7};
		
		
		for(int i = 0 ; i<input.length; i++)
		{
			for(int j = i+1; j< input.length; j++)
			{
				
				if(input[i] == input[j])
				{
					System.out.println(input[i]);
					break;
				}
			}
		}

	}

}
