package StringPrograms;

public class LogestWordInSentence {

	public static void main(String[] args) 
	{
	
		String input ="Java is the best programming Language";
		
		String [] words = input.split(" ");
		
		String longest="";
		
		for(String word: words)
		{
			if(word.length() > longest.length())
			{
				longest= word;	
			}
			
			
		}
		
		System.out.println(longest);
	}

}
