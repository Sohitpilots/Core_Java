package com.sohit.ArrayList;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ArrayListDemo5 
{
	public static void main(String[] args) 
	{
		ArrayList<String> city = new ArrayList<>();
		city.add("Hyderabad");
		city.add("Delhi");
		city.add("Banglore");
		city.add("Chennai");
		
		List<String> synchronizedList = Collections.synchronizedList(city);
		synchronizedList.forEach(System.out::println);
		
		 

	}

}
