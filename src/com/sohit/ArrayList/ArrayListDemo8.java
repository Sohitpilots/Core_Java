package com.sohit.ArrayList;

import java.util.ArrayList;

public class ArrayListDemo8 
{
	public static void main(String[] args) 
	{
		ArrayList<String> original = new ArrayList<>();
		original.add("BCA");
		original.add("MCA");
		original.add("BBA");
		original.add("B Tech");
		
		System.out.println("Copy the original data by using clone & copy constructor");
		
		@SuppressWarnings("unchecked")
		ArrayList<String> cloned = (ArrayList<String>) original.clone();
		System.out.println(cloned);
		
		System.out.println("By using Copy Constructor");
		ArrayList<String> copyCons = new ArrayList<>(original);
		System.out.println(copyCons);
	}

}
