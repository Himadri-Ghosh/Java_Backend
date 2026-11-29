package com.kodewala.collections1;

public class Driver 
{
	public static void main(String args[])
	{
//	1.store the price --> container(box) which holds integer value
		int price[] = {200, 3000, 5000, 400, 260, 500, 900, 8900, 49023};  // Memory --> Heap --> stre to Database(JDBC)
		
//		2. process --> find the price value above 1000
		for(int index=0; index<price.length; index++)
		{
			int currentPrice = price[index];
			
			
			if(currentPrice > 1000)
			{
				System.out.println(currentPrice);
			}
			
		}
	}
}
