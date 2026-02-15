package com.sohit.ArrayList;

import java.util.List;

public class ImmutableList 
{
	public static void main(String[] args) 
	{
		List<Integer> listOfNumber = List.of(1,2,3,4,5);
		
		//java.lang.UnsupportedOperationException
//		listOfNumber.add(6);
//      listOfNumber.remove(0);
//		listOfNumber.set(0, 100);
	    
		listOfNumber.forEach(System.out::println);
	}
}
