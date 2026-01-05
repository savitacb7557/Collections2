package com.tcs.training.coll.conversions;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public class Conversions {

	public static void main(String[] args) {
		String data[] = {"Apple","dell","Lenovo","Samsung","Oppo"};
		
		Collection<String> coll=List.of(data);
		
		ArrayList<String> al = new ArrayList<>(coll);
		
		System.out.println(al);
		
		ArrayList<String> al2 = new ArrayList<>();
		
		Collections.addAll(al2, data);//it will adds all the elements of data to al2
		
		System.out.println(al2);
		
		String data2[] = new String[al2.size()];
		
		al2.toArray(data2);//used to convert implementations to an array
		
		for(String s:data2) {
			System.out.println(s);
		}
		
		
		
	}
}
