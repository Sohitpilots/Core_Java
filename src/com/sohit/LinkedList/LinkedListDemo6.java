package com.sohit.LinkedList;

import java.util.LinkedList;

record Product(Integer id, String name)
{
	
}

public class LinkedListDemo6 
{
	public static void main(String[] args) 
	{
		LinkedList<Product> listOfProduct = new LinkedList<Product>();
		listOfProduct.add(new Product(2, "ApplePhone"));
		listOfProduct.add(new Product(1, "MiPhone"));
		listOfProduct.add(new Product(3, "VivoPhone"));
		
		Product product = listOfProduct.get(0);
		System.out.println(product);
		
		System.out.println("Sorting based on the ID :");
		listOfProduct.sort((p1, p2)-> Integer.compare(p1.id(), p2.id()));
		listOfProduct.forEach(System.out::println);
	}
}
