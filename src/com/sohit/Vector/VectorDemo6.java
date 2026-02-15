package com.sohit.Vector;

import java.util.Vector;

record Manager(Integer id, String name, Double salary)
{
	
}

public class VectorDemo6 
{
	public static void main(String[] args) 
	{
		Vector<Manager> listOfManager = new Vector<>();
		listOfManager.add(new Manager(333, "Scott", 72000D));
		listOfManager.add(new Manager(444, "Smith", 65000D));
		listOfManager.add(new Manager(222, "Alen", 44000D));
		listOfManager.add(new Manager(111, "John", 55000D));
		listOfManager.add(new Manager(555, "Martin", 49000D));
		
		//delete the employee object whose id is 444
		for(Manager manager : listOfManager)
		{
			if(manager.id()==444)
			{
				listOfManager.remove(manager);
				break;
			}
		}
		
		listOfManager.forEach(System.out::println);
	}
}
