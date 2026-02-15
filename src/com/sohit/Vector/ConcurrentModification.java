package com.sohit.Vector;

import java.util.Vector;

public class ConcurrentModification 
{
	public static void main(String[] args) 
	{
		Vector<String> city = new Vector<>();
		city.add("Hyderabad");
		city.add("Pune");
		city.add("Kolkata");
		
		for(String citys : city)
		{
			System.out.println(citys);
			city.add("GOA");
		}	 
	}
}
