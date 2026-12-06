package com.kodewala.hashSet5;

public class Customer 
{
	String firstName;
	String lastName;
	String email;
	
	Customer(String firstName, String lastName, String email)
	{
		this.firstName = firstName;
		this.lastName = lastName;
		this.email = email;
	}
	
	@Override
	public int hashCode()
	{
		return 936482932;
	}
}
