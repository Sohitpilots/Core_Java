package com.sohit.ArrayList;

import java.util.ArrayList;
import java.util.Collections;

record CustomerQ(Integer custId, String custName, Double custSal) implements Comparable<CustomerQ>
{
	public int compareTo(CustomerQ c2)
	{
		return this.custName.compareTo(c2.custName);
	}
}

public class ArrayListDemo1 
{
	public static void main(String[] args) 
	{
		ArrayList<CustomerQ> listOfCustomer = new ArrayList<>();
		listOfCustomer.add(new CustomerQ(111, "Scott", 800D));
		listOfCustomer.add(new CustomerQ(222, "Smith", 1200D));
		listOfCustomer.add(new CustomerQ(333, "Alen", 1800D));
		listOfCustomer.add(new CustomerQ(444, "Martin", 1500D));
		listOfCustomer.add(new CustomerQ(555, "John", 1300D));
		
		System.out.println("Original Customer Object :");
		listOfCustomer.forEach(System.out::println);
		
		Collections.sort(listOfCustomer);
		System.out.println("Sorted based on the name :");
		listOfCustomer.forEach(System.out::println);
	}

}
