package com.sohit.Vector;

import java.util.Arrays;
import java.util.Collections;
import java.util.Vector;

public class VectorDemo5 
{
	public static void main(String[] args) 
	{
		Vector<String> listOfCity = new Vector<>();
		listOfCity.add("Surat");
		listOfCity.add("Pune");
		listOfCity.add("Ahmadabad");
		listOfCity.add("Vanaras");
		
		Collections.sort(listOfCity);
		listOfCity.forEach(System.out::println);
		
		System.out.println("---------------");
		
		Vector<Integer> listOfNumber = new Vector<>();
		listOfNumber.add(500);
		listOfNumber.add(800);
		listOfNumber.add(400);
		listOfNumber.add(300);
		listOfNumber.add(600);
		listOfNumber.add(200);
		listOfNumber.add(700);
		listOfNumber.add(100);
		
		System.out.println("Original Data...");
		System.out.println(listOfNumber);
		
		System.out.println("Ascending Order...");
		Collections.sort(listOfNumber);
		System.out.println(listOfNumber);
		
		System.out.println("Descending Order...");
		Collections.sort(listOfNumber,((i1, i2)->Integer.compare(i2, i1)));
		System.out.println(listOfNumber);
		
		Vector<String> listOfFruits = new Vector<>();
		listOfFruits.add("Orange");
		listOfFruits.add("Apple");
		listOfFruits.add("Mango");
		
		//Converting Our Vector(Collection Object) into Array
		Object[] fruits = listOfFruits.toArray();
		System.out.println(Arrays.toString(fruits));
		 
	}

}
