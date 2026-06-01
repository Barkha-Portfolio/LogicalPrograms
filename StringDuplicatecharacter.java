package Test;

public class StringDuplicatecharacter {

	public static void main(String[] args) 
	{
		
		String input = "Programming";
		
		char [] ch = input.toCharArray();
		
		
		for(int i = 0; i< ch.length; i++)
		{
			int count =1;
			
			if (ch[i] == ' ') {
                continue;
            }
			
			for(int j =i+1 ; j<ch.length; j++)
			{
				if(ch[i] == ch[j])
				{
					count++;
					ch[j]= ' ';
				}
			}
			
			System.out.println(ch[i]+ " : "+count);
			
		}

	}

}
