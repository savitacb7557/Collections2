package com.tcs.training.coll.conversions;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

public class exgenerics {
	
	static void m(List<?>list) {
		
	}
	
	static void m1(List<Object>list) {
		
	}	
	
	static void m2(List<?extends Number> list) {
		//for(Integer i:list) {}---incorrrect as we are trying to pass Number variables to Integer---leads to downcasting
	for(Number n:list) {
		System.out.println(n);
	}
	
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ArrayList<Integer> al = new ArrayList<>();
		al.add(100);
		al.add(25);
		al.add(200);
		al.add(05);
		al.add(54);
		m2(al);//for the method m2 we are passing "extends Number" as argumnet that will allow us to hold integer values.

		List<Object> all=new ArrayList<>();
		m1(all);//this will not throws any error as we are passing Object as argument for m2 method aswell for all list.
		
		
		ArrayDeque<String> ad1 = new ArrayDeque<>();
		//m(ad1);
		
		ArrayDeque<Object> ad2 = new ArrayDeque<>();
		//m1(ad2);
		
		//ArrayDeque ad2 = new ArrayDeque();--incorrect
		
		//ArrayDeque<String> ad3= new ArrayDeque<Object>();--incorrect
		
		//ArrayDeque<Object> ad3= new ArrayDeque<String>();--incorrect
		
		Deque<String> ad31 = new ArrayDeque<>();//correct as Deque is parent class of ArrayDeque and it is doing upcasting
		
	}

}
