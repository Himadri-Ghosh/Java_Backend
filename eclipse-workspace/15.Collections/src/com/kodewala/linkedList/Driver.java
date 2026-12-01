package com.kodewala.linkedList;

import java.util.LinkedList;

public class Driver {

	public static void main(String[] args) 
	{
//		Creating linkedlist which can store an elements.
		LinkedList<String> list = new LinkedList<String>();
		
//		Storing elements
		list.add("BLR");
		list.add("CH");
		list.add("HYD");
		list.add("Mysore");
		list.add("DL");
		list.add("CG");
		list.add("AHM");
		
		list.add("AHM");
		
		list.remove(1);
		System.out.println(list);
	}

}
