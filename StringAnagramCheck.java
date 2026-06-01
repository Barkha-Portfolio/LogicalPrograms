package StringPrograms;

import java.util.Arrays;

public class StringAnagramCheck {

	public static void main(String[] args) 
	{
		
		String str1= "Race";
		String str2= "Cared";
		
		str1 = str1.toLowerCase();
		str2 = str2.toLowerCase();
		
		char [] arr1= str1.toCharArray();
		char [] arr2= str2.toCharArray();
		
		Arrays.sort(arr1);
		Arrays.sort(arr2);
		
		if(Arrays.equals(arr1, arr2))
		{
			System.out.println("Strings are Anagram Strings");
		}
		else
		{
			System.out.println("Strings are not Anagram Strings");
		}
	}

}
