package com.kodewala.collections2;

import java.util.ArrayList;

public class ArrayListExp1 
{
	public static void main(String args[])
	{
//		default capacity = 10
		ArrayList<String> list = new ArrayList<String>(100); // grow dynamically
		
		list.add("Bangalore");
		list.add("Delhi");
		list.add("Kolkata");
		list.add("Mumbai");
		list.add("Pune");
		
		list.add("Bangalore");
		list.add("Delhi");
		list.add("Kolkata");
		list.add("Mumbai");
		list.add("Pune");
		
		list.add("Jaipur");
		
		System.out.println(list);
	}
}
