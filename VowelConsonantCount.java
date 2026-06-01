package StringPrograms;

public class VowelConsonantCount {

	public static void main(String[] args) 
	{
		
		String input= "Java Programming";
		
		input=input.toLowerCase();
		
		int vovels=0;
		int Consonant= 0;
		
		for(int i=1 ; i<= input.length()-1; i++)
		{
			
			char ch = input.charAt(i);
			
			
			if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u')
			{
				vovels++;
			}
			else if(ch >= 'a' && ch <= 'z')
			{
				Consonant++;
			}
		}
		
		System.out.println("Total Vovels are:"+vovels);
		System.out.println("Total Consonant are:"+Consonant);
	}

}
