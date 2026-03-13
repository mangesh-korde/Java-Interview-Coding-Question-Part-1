package com.mangesh;

import java.util.HashMap;
import java.util.Map.Entry;
import java.util.Set;

public class PrintFirstNonRepeatingCharacter {

	
	public static void main(String[] args) {
		
		
		String name="karank";
		
		HashMap<Character,Integer> hm=new HashMap<>();
		
		for(int i=0;i<name.length();i++)
		{
			char ch=name.charAt(i);
			
			if(hm.containsKey(ch))
			{
				hm.put(ch, hm.get(ch)+1);
			}
			else
			{
				hm.put(ch, 1);
			}
		}
		
		Set<Entry<Character, Integer>> entrySet = hm.entrySet();
		
		for(Entry<Character,Integer> data: entrySet)
		{
			if(data.getValue()==1)
			{
				System.out.println(data.getKey());
				break;
			}
		}
	}
}
