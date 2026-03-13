package com.mangesh;

public class Palindrome {

	public static void main(String[] args) {
		
		
		String name="madam";
		
		String reverse="";
		for(int i=name.length()-1;i>=0;i--)
		{
			char ch=name.charAt(i);
			 reverse+=ch;
			
		}
		
		if(name.equals(reverse))
		{
			System.out.println("String is Palindrome...");
		}
		else
		{
			System.out.println("String is not Palindrome...");
		}
	}
}
