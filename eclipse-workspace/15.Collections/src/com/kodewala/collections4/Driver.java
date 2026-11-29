package com.kodewala.collections4;

import java.util.ArrayList;

public class Driver {

	public static void main(String[] args) 
	{
		ArrayList<String> cities = new ArrayList<String>();
		cities.add("Bangalore");
		cities.add("Mysore");
		cities.add("Hyd");
		cities.add("CH");
		cities.add("AHM");
		cities.add("DL");
		cities.add("Mumbai");
		
//		cities.remove(3);
		cities.add(3, "Kolkata");
		System.out.println();
	}

}
