package com.sohit.ArrayList;

//Collection Program
import java.util.Collections;
import java.util.Vector;

record CustomerP(Integer id, String name) implements Comparable<CustomerP>
{
	public int compareTo(CustomerP c2)
	{
		return this.name.compareTo(c2.name);
	}
}

public class CustomerComparable 
{
	public static void main(String[] args) 
	{
		Vector<CustomerP> listOfCustomer = new Vector<>();
		listOfCustomer.add(new CustomerP(333, "Scott"));
		listOfCustomer.add(new CustomerP(222, "Aryan"));
		listOfCustomer.add(new CustomerP(111, "Zuber"));
		
		Collections.sort(listOfCustomer);
		for(CustomerP customer : listOfCustomer)
		{
			System.out.println(customer);
		}
	}
}

