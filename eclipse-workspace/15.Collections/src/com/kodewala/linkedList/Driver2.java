package com.kodewala.linkedList;

import java.util.LinkedList;

public class Driver2 {

	public static void main(String[] args) 
	{
		LinkedList<String> list = new LinkedList<String>();
		
		list.add("DL");
		list.add("BLR");
		list.add("CH");
		list.add("KL");
		list.add("MUM");
		list.add("HYD");
		
		list.add(2, "AHM");
		
		System.out.println(list);
	}

}
