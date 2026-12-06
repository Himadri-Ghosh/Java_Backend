package com.kodewala.hashSet1;

import java.util.HashSet;
import java.util.Set;

public class Driver3 {

	public static void main(String[] args) 
	{
		Set<String> set = new HashSet<String>();
		
//		String a = "FB";
//		String b = "Ea";
		
		set.add("FB");
		set.add("Ea");

//		System.out.println(a.hashCode());
//		System.out.println(b.hashCode());
		
		System.out.println(set);
	}

}
