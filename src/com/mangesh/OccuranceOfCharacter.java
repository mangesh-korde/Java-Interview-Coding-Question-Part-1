package com.mangesh;

import java.util.HashMap;
import java.util.Map.Entry;
import java.util.Set;

public class OccuranceOfCharacter {

	public static void main(String[] args) {
		
		
		String name="shrirampur";
		
		HashMap<Character,Integer> hs=new HashMap<>();
		
		for(int i=0;i<name.length();i++)
		{
			char ch=name.charAt(i);
			
			if(hs.containsKey(ch))
			{
				hs.put(ch, hs.get(ch)+1);
			}
			else
			{
				hs.put(ch,1);
			}
		}
		
		System.out.println("Frequency Of Each Character:");
		
		  Set<Entry<Character, Integer>> entrySet = hs.entrySet();
		  
		  for(Entry<Character,Integer> data: entrySet)
		  {
			  System.out.println(data.getKey()+" = "+data.getValue());
		  }
	}
}
