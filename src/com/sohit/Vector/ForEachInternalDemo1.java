package com.sohit.Vector;

import java.util.Vector;
import java.util.function.Consumer;

public class ForEachInternalDemo1 
{
	public static void main(String[] args) 
	{
		Vector<String> listOfCity = new Vector<>();
		listOfCity.add("Hyderabad");
		listOfCity.add("Kolkata");
		listOfCity.add("Pune");
		listOfCity.add("Indore");
		listOfCity.add("Mumbai");
		
		//Anonymous inner class for consumer
		Consumer<String> consumer = new Consumer<String>()
				{
			        public void accept(String city)
			        {
			        	System.out.println(city.toUpperCase());
			        }
				};
				
				listOfCity.forEach(consumer);
	}

}
