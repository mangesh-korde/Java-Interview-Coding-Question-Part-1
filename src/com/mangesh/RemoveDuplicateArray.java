package com.mangesh;

import java.util.HashSet;

public class RemoveDuplicateArray {

	public static void main(String[] args) {
		
	
	int a[]= {4,6,7,9,4};
	 
	HashSet<Integer> hs=new HashSet<>();
	
	for(int num:a)
	{
		if(!hs.contains(num))
		{
			hs.add(num);
		}
	}
	
	System.out.println(hs);
	
	}
}
