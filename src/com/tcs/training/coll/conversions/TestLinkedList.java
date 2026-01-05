package com.tcs.training.coll.conversions;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.ListIterator;

public class TestLinkedList {

	public static void main(String[] args) {
		
		LinkedList<String> data = new LinkedList<>();
		data.add("one");
		data.add("two");
		data.add("three");
		data.add("one");
		data.add("four");
		data.add("null");
		data.add("five");
		data.add("null");
		
		System.out.println(data);
		System.out.println(data.size());		

		ListIterator<String> ltr = data.listIterator();

		while(ltr.hasNext()) {
			String str = ltr.next();
		}
		
		System.out.println(data);
		
		/*ListIterator<String> lt =  (ListIterator<String>) data.descendingIterator();
		while(lt.hasNext()) {
			String str = lt.next();
			System.out.println(str);
		}*/
		
		
		

		
	}

}
