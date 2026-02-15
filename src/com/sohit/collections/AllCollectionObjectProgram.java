package com.sohit.collections;

import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.ListIterator;
import java.util.Vector;

public class AllCollectionObjectProgram 
{
	public static void main(String[] args) 
	{
		ArrayList<String> list = new ArrayList<>();
		list.add("Mohit");
		list.add("Rohit");
		list.add("Mohan");
		list.add("Sumit");
		
		System.out.println("1) By using Iterator method:");
		Iterator<String> it = list.iterator();
		while(it.hasNext())
		{
			System.out.println("Iterator method:"+it.next());
		}
		
		System.out.println("2) By using for-each loop :");
		for(String s : list)
		{
			System.out.println("For-Each:"+s);
		}
		
		System.out.println("3) By using ListIterator method:");
		ListIterator<String> lt = list.listIterator();
		while(lt.hasNext())
		{
			System.out.println("ListIterator:"+lt.next());
		}
		
		Vector<String> lists = new Vector<>();
		lists.add("Hyderabad");
		lists.add("Mumbai");
		lists.add("Bhopal");
		System.out.println("4) By using Enumeration method:");
		Enumeration<String> elements = lists.elements();
		while(elements.hasMoreElements())
		{
			System.out.println(elements.nextElement());
		}
		
		System.out.println("5) By using toArray method:");
		Object[] arr = lists.toArray();
		for(Object obj : arr)
		{
			System.out.println("toArray:"+obj);
		}
		
	}

}
