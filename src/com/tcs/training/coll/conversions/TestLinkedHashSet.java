package com.tcs.training.coll.conversions;

import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;

public class TestLinkedHashSet {

	public static void main(String[] args) {
		
		List<Integer> list=Arrays.asList(12,15,56,12,35,47,87,35);
		LinkedHashSet<Integer> listnos = new LinkedHashSet<>(list);
		System.out.println("Elements of  List listnos:"+listnos);
		
		
		LinkedHashSet<Integer> nos = new LinkedHashSet<>();
		nos.add(Integer.valueOf(10));
		nos.add(85);
		nos.add(Integer.valueOf(07));
		nos.add(Integer.valueOf(25));
		nos.add(Integer.valueOf(55));
		nos.add(Integer.valueOf(97));
		nos.add(Integer.valueOf(25));
		
		System.out.println("Elements of  LinkedHashSet are:"+nos);
		System.out.println(nos.size());//results as 5, as it doesn't allows duplication of elements.	
		
		

	}

}
