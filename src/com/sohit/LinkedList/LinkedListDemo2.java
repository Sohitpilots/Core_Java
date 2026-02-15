package com.sohit.LinkedList;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.function.UnaryOperator;

public class LinkedListDemo2 
{
	public static void main(String[] args) 
	{
		LinkedList<String> list = new LinkedList<>();
		list.addFirst("Sohit");
		list.add("Rahul");
		list.addLast("Ravi");
		
		System.out.println(list.getFirst());
		System.out.println(list.getLast());
		
		list.removeFirst();
		list.removeLast();
		
		System.out.println(list); 
		System.out.println("---------------------");
		
		List<String> listOfName = Arrays.asList("Sohit", "Rahul", "Ravi");
		
		LinkedList<String> names = new LinkedList<>(listOfName);
		
		UnaryOperator<String> convertToUpper = str -> str.toUpperCase();
		names.replaceAll(convertToUpper);
		names.forEach(System.out::println);
	}

}
