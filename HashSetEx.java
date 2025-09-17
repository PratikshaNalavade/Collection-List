package com.listexample;

import java.util.HashSet;

public class HashSetEx {

	public static void main(String[] args) {
		HashSet<Integer> hs=new HashSet<Integer>();
		hs.add(20);
		hs.add(76);
		System.out.println("First: "+hs.add(12)); //this element is present into the set
		hs.add(45);
		System.out.println("Second: "+hs.add(12)); //set does not contain repeated values
		
		System.out.println(hs);
	
	}

}
