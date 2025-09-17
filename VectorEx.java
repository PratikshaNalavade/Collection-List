package com.listexample;

import java.util.Vector;

public class VectorEx {

	public static void main(String[] args) {
		Vector<Integer> v1=new Vector<Integer>();
		v1.add(10);
		v1.add(23);
		v1.add(76);
		v1.add(34);
		
		System.out.println(v1);
		System.out.println(v1.capacity());
		System.out.println(v1.toString()); //represent the string
		

	}

}
