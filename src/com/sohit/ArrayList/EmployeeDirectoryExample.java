package com.sohit.ArrayList;

import java.util.ArrayList;
import java.util.Scanner;

class Employee
{
	private String name;
	private String position;
	private double salary;
	
	public Employee(String name, String position, double salary)
	{
		this.name = name;
		this.position = position;
		this.salary = salary;
	}
	
	public void setName(String name)
	{
		this.name = name;
	}
	public String getName()
	{
		return name;
	}
	
	public void setPosition(String position)
	{
		this.position = position;
	}
	public String getPosition()
	{
		return position;
	}
	
	public void setSalary(double salary)
	{
		this.salary = salary;
	}
	public double getSalary()
	{
		return salary;
	}
	
	public String toString()
	{
		return "Employee[name="+name+", position="+position+", salary="+salary+"]";
	}	
}

class Directory
{
	private ArrayList<Employee> employees;
	
	public Directory()
	{
		employees = new ArrayList<>();
	}
	
	public void addEmployee(Employee employee)
	{
		employees.add(employee);
	}
	
	public void displayAllEmployees()
	{
		for(Employee emp : employees)
		{
			System.out.println(emp);
		}
		System.out.println();
	}
	
	public void updateEmployee(int index, Employee updatedEmployee)
	{
		if(index>=0 && index<employees.size())
		{
			employees.set(index, updatedEmployee);
		}
	}
	
	public void deleteEmployee(int index)
	{
		if(index>=0 && index<employees.size())
		{
			employees.remove(index);
		}
	}	
}


public class EmployeeDirectoryExample 
{
	public static void main(String[] args) 
	{ 
		Directory directory = new Directory();
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter Employee Name:");
		String name1 = sc.nextLine();
		
		System.out.print("Enter Employee Position:");
		String position1 = sc.nextLine();
		
		System.out.print("Enter Employee Salary:");
		double salary1 = Double.parseDouble(sc.nextLine());
		
		Employee emp1 = new Employee(name1, position1, salary1);
		directory.addEmployee(emp1);
		
		System.out.print("Enter Employee Name:");
		String name2 = sc.nextLine();
		
		System.out.print("Enter Employee Position:");
		String position2 = sc.nextLine();
		
		System.out.print("Enter Employee Salary:");
		double salary2 = Double.parseDouble(sc.nextLine());
		
		Employee emp2 = new Employee(name2, position2, salary2);
		directory.addEmployee(emp2);
	
		 System.out.println("\nInitial Employee List:");
	     directory.displayAllEmployees();

	        System.out.print("Enter updated position for second employee: ");
	        String newPosition = sc.nextLine();

	        System.out.print("Enter updated salary for second employee: ");
	        double newSalary = sc.nextDouble();

	        Employee updatedEmployee = new Employee(name2, newPosition, newSalary);
	        directory.updateEmployee(1, updatedEmployee);

	        // Display after update
	        System.out.println("\nAfter Updating Employee:");
	        directory.displayAllEmployees();

	        // Delete first employee
	        directory.deleteEmployee(0);

	        // Final display
	        System.out.println("\nAfter Deleting First Employee:");
	        directory.displayAllEmployees();

	        sc.close();
	}

}
