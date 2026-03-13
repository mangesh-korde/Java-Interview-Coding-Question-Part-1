package com.mangesh;

import java.util.ArrayList;
import java.util.Collections;

public class SortArrayList {

	public static void main(String[] args) {
		
		ArrayList<Integer> list=new ArrayList<>();
		
		list.add(12);
		list.add(23);
		list.add(56);
		list.add(21);
		
		Collections.sort(list);
		System.out.println(list);
	}
}
