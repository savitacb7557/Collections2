package com.tcs.training.coll.conversions;

import java.util.Iterator;
import java.util.PriorityQueue;

public class TestPriorityQueue {

	public static void main(String[] args) {
		
		PriorityQueue<Integer> pq=new PriorityQueue<>();
		
		pq.offer(Integer.valueOf(2));
		pq.offer(Integer.valueOf(7));
		pq.offer(Integer.valueOf(1));
		pq.offer(Integer.valueOf(6));
		pq.offer(Integer.valueOf(3));
		pq.offer(Integer.valueOf(5));
		pq.offer(Integer.valueOf(6));
		pq.offer(Integer.valueOf(8));
		//pq.offer(Integer.valueOf(null));--will throws  java.lang.NumberFormatException: Cannot parse null string
		//pq.offer(10);
		
		System.out.println(pq.size());
		
		System.out.println(pq);
		
		for(int i=0;i<pq.size();i++) {
			//System.out.println(pq.peek());////only returns the element and not removes.
			System.out.println(pq.poll());//return and removes the element
			System.out.println(pq);
			System.out.println(pq.element());//removes the top elements
			
		}
		/*
		Iterator<Integer> itr=pq.iterator();
		while(itr.hasNext()) {
			System.out.println(itr.next());
		}*/
		
	}

}
