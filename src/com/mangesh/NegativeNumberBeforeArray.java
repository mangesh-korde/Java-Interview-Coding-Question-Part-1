package com.mangesh;

import java.util.Arrays;

public class NegativeNumberBeforeArray {

	public static void main(String[] args) {
		
		int a[]= {23,-7,42,56,2,-1,-8};
		
		int k=0;
		int b[]=new int[a.length];
		
		for(int i=0;i<a.length;i++)
		{
			if(a[i]<0)
			{
				b[k]=a[i];
				k++;
			}
			
		}
		
		for(int i=0;i<a.length;i++)
		{
			if(a[i]>0)
			{
				b[k]=a[i];
				k++;
			}
			
		}
		

		for(int i=0;i<b.length;i++)
		{
			System.out.println(b[i]);
			
		}
		
	}
}
