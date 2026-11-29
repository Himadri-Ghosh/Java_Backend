package com.kodewala.collections4;

import java.util.ArrayList;

public class Driver2 {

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
		
//		cities.remove(0);
		cities.remove(4);
//		cities.remove(6);
		
//		cities.add(0, "Kolkata");
//		cities.add(4, "Kolkata");
	}

}
