package StringPrograms;

public class ReverseEachWord {

	public static void main(String[] args) 
	{
		
		String input= "Java is easy";
		
		String [] words = input.split(" ");
		
		for(String word : words)
		{
			String Reversed = new StringBuilder(word).reverse().toString();
			
			System.out.print(Reversed + " ");
		}

	}

}
 