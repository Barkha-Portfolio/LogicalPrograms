package Test;

import java.util.*;

public class ReverseLinkedlist {

	public static void main(String[] args) 
	{
		
		LinkedList<Integer> list = new LinkedList<>();
		
		list.add(12);
		list.add(34);
		list.add(56);
		list.add(37);
		
		LinkedList<Integer> rev = new LinkedList<>();
		
		for(int i = list.size()-1; i >= 0; i-- )
		{
			rev.add(list.get(i));
		}

		System.out.println(rev);
	}

}
