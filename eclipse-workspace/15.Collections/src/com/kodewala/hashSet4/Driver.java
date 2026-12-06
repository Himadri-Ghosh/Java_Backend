package com.kodewala.hashSet4;

import java.util.HashSet;

public class Driver {

	public static void main(String[] args) 
	{
		Customer c1 = new Customer("Abhi", "Mondal", "am@kw123");
		Customer c2 = new Customer("Kamal", "Das", "kd@kw725");
		Customer c3 = new Customer("Shymal", "Ghosh", "sg@kw290");
		Customer c4 = new Customer("Abhi", "Mondal", "am@kw123");
		
		System.out.println(c1.equals(c4));
		
		HashSet<Customer> customer = new HashSet<Customer>();
		
		customer.add(c1);
		customer.add(c2);
		customer.add(c3);
		customer.add(c4);
		
		System.out.println(customer.size());
	}

}
