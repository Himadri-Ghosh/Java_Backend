package com.kodewala.hashSet5;

import java.util.HashSet;

public class Driver {

	public static void main(String[] args) 
	{
		Customer c1 = new Customer("Abhi", "Kumar", "ak@kw123");
		Customer c2 = new Customer("Kamal", "Das", "kd@kw624");
		Customer c3 = new Customer("Suman", "Mondal", "sm@kw374");
		Customer c4 = new Customer("Prity", "Kumari", "pk@kw039");
		Customer c5 = new Customer("Abhi", "Kumar", "ak@kw123");
		Customer c6 = new Customer("Abhi", "Kumar", "ak@kw123");
		Customer c7 = new Customer("Kamal", "Das", "kd@kw624");
		Customer c8 = new Customer("Suman", "Mondal", "sm@kw374");
		Customer c9 = new Customer("Prity", "Kumari", "pk@kw039");
		
		HashSet<Customer> customer = new HashSet<Customer>(64);
		
		customer.add(c1);
		customer.add(c2);
		customer.add(c3);
		customer.add(c4);
		customer.add(c5);
		customer.add(c6);
		customer.add(c7);
		customer.add(c8);
		customer.add(c9);
		
		
		System.out.println(customer.size());
		
		customer.remove(c9);
		customer.remove(c8);
		customer.remove(c7);
		customer.remove(c6);
		customer.remove(c5);
		
		System.out.println(customer.size());
	}

}
