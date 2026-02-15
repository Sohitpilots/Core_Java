package com.sohit.ArrayList;

import java.util.Vector;

public class ConcurrentModificationException 
{
	public static void main(String[] args) 
	{
		Vector<String> city = new Vector<>();
		city.add("Hyderabad");
		city.add("Pune");
		city.add("Mumbai");
		city.add("Kolkata");
		
		for(String citys : city)
		{
			System.out.println(citys);
			city.add("Goa");   //ConcurrentModificationException
		}
	}
}
