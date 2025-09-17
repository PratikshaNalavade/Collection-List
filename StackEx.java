package com.listexample;

import java.util.Stack;

public class StackEx {

	public static void main(String[] args) {
		Stack<Integer> s1=new Stack<Integer>();
		s1.push(20);
		s1.push(10);
		s1.push(30);
		s1.push(40);
		
		System.out.println(s1);
		System.out.println("Peek: "+s1.peek()); //shows the top most element of the stack
		System.out.println("Pop: "+s1.pop()); //remove the top most element from the stack
		System.out.println(s1);
		

	}

}
