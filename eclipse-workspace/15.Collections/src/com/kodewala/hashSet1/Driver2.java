package com.kodewala.hashSet1;

import java.util.HashSet;

public class Driver2 {

	public static void main(String[] args) 
	{
		String element = "CH";
		int hash = element.hashCode();
		System.out.println(hash);
		
//		Bitwise AND operator hash & (N-1) --> 2149 && 15 
		
		int spradHash = hash^(hash >>> 16);
		
		int index = spradHash & 15; // till java 7
		System.out.println(index);
		
		
		HashSet<String> cities = new HashSet<String>();
		
		cities.add("BLR");
		cities.add("DL");
		cities.add("AHM");
		cities.add("KL");
		cities.add("CH");
		cities.add("AHM");
		cities.add("CG");
		
		System.out.println(cities);
	}

}
