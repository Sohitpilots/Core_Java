package com.sohit.ArrayList;

//Array Program
import java.util.Arrays;

record EmployeeR(Integer id, String name) implements Comparable<EmployeeR>
{
	@Override
	public int compareTo(EmployeeR e2)
	{
		return this.name.compareTo(e2.name);
	}
}

class EmployeeComparable 
{
	public static void main(String[] args) 
	{
		EmployeeR []employees = new EmployeeR[3];
		employees[0] = new EmployeeR(333, "Scott");
		employees[1] = new EmployeeR(111, "Zuber");
		employees[2] = new EmployeeR(222, "Aryan");
		
		Arrays.sort(employees);
		
		for(EmployeeR employee : employees)
		{
			System.out.println(employee);
		}
	}
}

