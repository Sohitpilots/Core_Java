package com.sohit.ArrayList;

import java.util.ArrayList;

public class ArrayListDemo 
{
	public static void main(String[] args) 
	{ 
		ArrayList<Integer> numbers = new ArrayList<>(20);
		
		numbers.add(100);
		numbers.add(200);
		numbers.add(300);
		numbers.add(400);
		numbers.add(500);
		
		int sum = 0;
		for(int number : numbers)
		{
			sum += number;
		}
		System.out.println("Sum of numbers: "+sum);
	}

}
