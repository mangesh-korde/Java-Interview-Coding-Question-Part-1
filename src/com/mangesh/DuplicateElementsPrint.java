package com.mangesh;

import java.util.HashSet;

public class DuplicateElementsPrint {
   
	public static void main(String[] args) {
		
	

	int a[]= {6,4,2,2,5,4};
	
	HashSet<Integer> hs=new HashSet<>();
	
	System.out.println("Print Duplicate Elements:");
	for(int num:a)
	{
		if(hs.contains(num))
		{
			System.out.println(num);
		}
		else
		{
			hs.add(num);
		}
	}
	}
}
