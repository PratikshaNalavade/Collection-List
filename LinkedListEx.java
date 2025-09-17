package com.listexample;

import java.util.LinkedList;

public class LinkedListEx {

	public static void main(String[] args) {
		LinkedList<String> ll=new LinkedList<String>();
		ll.add("Pratiksha");
		ll.add("Shweta");
		ll.add("Reshma");
		ll.add("Megha");
		
		System.out.println(ll);
		ll.addFirst("Akanksha"); //add element at first index
		System.out.println("After adding element at first index: "+ll);
		ll.lastIndexOf("Vijaya"); //add element at last index
		System.out.println("After adding element at last index:"+ll);
		
		System.out.println(ll.contains("Megha")); //it checks that it contains the given element is present into the string or not
		System.out.println(ll.getFirst()); //print the first element of the string
		System.out.println(ll.isEmpty()); //checks the list is empty or not
		System.out.println("Pop: "+ll.pop()); //removes the first element from the list
		System.out.println(ll.remove(2)); //removes the particular element using the index value
	}

}
