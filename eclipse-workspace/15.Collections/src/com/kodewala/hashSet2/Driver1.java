package com.kodewala.hashSet2;

import java.util.HashSet;
import java.util.Set;

public class Driver1 {

	public static void main(String[] args) 
	{
		Set<String> set = new HashSet<String>();
		
		set.add("BLR");
		set.add("Delhi");
		set.add("Mumbai");
		set.add("Hydrabad");
		set.add("Ahmedabad");
		set.add("Mysore");
		set.add("Ahmedabad");
		set.add("Kolkata");
		
		System.out.println(set);
	}

}
