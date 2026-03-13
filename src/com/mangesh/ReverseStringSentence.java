package com.mangesh;

public class ReverseStringSentence {

	public static void main(String[] args) {
		
		String name="My Name is Mangesh";
		
		  String[] words = name.split(" ");
		  
		  for(String word:words)
		  {
			  String reverse=" ";
			  for(int i=word.length()-1;i>=0;i--)
			  {
				char ch=word.charAt(i);
				reverse+=ch;
				  
			  }
			  System.out.print(reverse+" ");
		  }
	}
}
