package com.mangesh;

import java.util.Scanner;

public class ReverseArray {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter Limit :");
		int n=sc.nextInt();
		
		int a[]=new int[n];
		
		System.out.println("Enter Numbers:");
		for(int i=0;i<n;i++)
		{
			int num=sc.nextInt();
			a[i]=num;
		}
		
		int b[]=new int[n];
		int k=0;
		for(int i=a.length-1;i>=0;i--)
		{
			b[k]=a[i];
			k++;
		}
		
		System.out.println("\nReverse Array:\n");
		for(int i=0;i<b.length;i++)
		{
			System.out.print(b[i]+" ");
		}
	}
}
