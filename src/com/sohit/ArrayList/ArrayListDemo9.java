package com.sohit.ArrayList;

import java.util.ArrayList;
import java.util.List;

public class ArrayListDemo9 
{
	public static void main(String[] args) 
	{
		ArrayList<Integer> list = new ArrayList<>();
		list.add(1);
		list.add(2);
		list.add(3);
		list.add(4);
		list.add(5);
		list.add(6);
		list.add(7);
		list.add(8);
		list.add(9);
		list.add(10);
		
		List<Integer> subList = list.subList(2, 5);
		System.out.println(subList);
		System.out.println("-------------------\n");
		
		//public boolean contains(Object obj)
		boolean contains = list.contains(1);
		System.out.println(contains);
		System.out.println("-------------------\n");
		
		//public int indexOf(Object obj)
		System.out.println(list.indexOf(2));
		System.out.println("-------------------\n");
		
		//public void removeIf(Predicate<T>p) [remove all the odd elements from the List]
		list.removeIf(num->num%2==0);
		list.forEach(System.out::println);
	}
}
