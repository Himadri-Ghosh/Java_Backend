package com.kodewala.collections1;

import java.util.ArrayList;

public class ArrayListExp1 {

	public static void main(String[] args) 
	{
		ArrayList<String> learners = new ArrayList<String>();
		
		learners.add("Rohit");
		learners.add("Amit");
		learners.add("Gautam");
		learners.add("Aman");
		learners.add("Rohit");
		learners.add("Aman");
		learners.add(null);
		learners.add(null);
		
		System.out.println(learners);
	}

}
