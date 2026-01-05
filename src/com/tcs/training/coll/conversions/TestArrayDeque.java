package com.tcs.training.coll.conversions;

import java.util.ArrayDeque;
import java.util.Arrays;

public class TestArrayDeque {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayDeque<Integer> ad = new ArrayDeque<>(Arrays.asList(25,29,65,45,12,78));
		
		ad.offer(45);
		ad.addFirst(72);
		ad.addLast(89);
		
		for(int i=0;i<9;i++) {
			System.out.println(ad.poll());
		}

	}

}
