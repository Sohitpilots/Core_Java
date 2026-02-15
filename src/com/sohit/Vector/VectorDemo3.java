package com.sohit.Vector;

import java.util.Vector;

record EmployeeV(Integer id, String name, Double salary)
{
	
}

public class VectorDemo3 
{
	public static void main(String[] args) 
	{
		Vector<EmployeeV>listOfEmployee = new Vector<>();
		listOfEmployee.add(new EmployeeV(333, "Scott", 800D));
		listOfEmployee.add(new EmployeeV(555, "Smith", 1200D));
		listOfEmployee.add(new EmployeeV(111, "Martin", 1500D));
		listOfEmployee.add(new EmployeeV(222, "John", 1800D));
		listOfEmployee.add(new EmployeeV(444, "Alen", 900D));
		
		System.out.println("Printing the original Data...");
		for(EmployeeV employee : listOfEmployee)
		{
			System.out.println(employee);
		}
		
		System.out.println("\n Printing the Employee Data whose salary >= 1500D");
		for(EmployeeV employee : listOfEmployee)
		{
			if(employee.salary() >= 1500)
			{
				System.out.println(employee);
			}
		}
		
		System.out.println("\n Sorting the Employee Object on Id :");
		listOfEmployee.sort((e1, e2)-> e1.id().compareTo(e2.id()));
		for(EmployeeV employee : listOfEmployee)
		{
			System.out.println(employee);
		}
	}

}
