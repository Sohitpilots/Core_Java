package com.sohit.ArrayList;

import java.util.ArrayList;
import java.util.Scanner;

record Customer(int custId, String customerName, String pickupLocation, String dropLocation, int distance, String phone)
{
	public Customer
	{
		if(custId<0)
		{
			throw new IllegalArgumentException("Validation Error: Customer ID must be positive.");
		}
		if(customerName==null || customerName.isBlank())
		{
			throw new IllegalArgumentException("Validation Error: Customer name cannot be null or blank.");
		}
		if(pickupLocation==null || pickupLocation.isBlank())
		{
			throw new IllegalArgumentException("Validation Error: Pickup location cannot be null or blank.");
		}
		if(dropLocation==null || dropLocation.isBlank())
		{
			throw new IllegalArgumentException("Validation Error: Drop location cannot be null or blank.");
		}
		if(distance<0)
		{
			throw new IllegalArgumentException("Validation Error: Distance cannot be negative.");
		}
		if(phone==null || !phone.matches("\\d{10}"))		
		{
			throw new IllegalArgumentException("Validation Error: Phone number must be 10 digits only.");
		}
	}
	
}

class CustomerService
{
	//non-static private field
	private ArrayList<Customer> customers;
	
	//no-argument constructor
	public CustomerService()
	{
		customers = new ArrayList<>();
	}
	
	public void addCustomer(Customer customer)
	{
		customers.add(customer);
	}
	
	public boolean isFirstCustomer(Customer customer)
	{
		for(Customer cust : customers)
		{
			if(cust.phone().equals(customer.phone()))
			{
				return false;
			}
		}
		return true;
	}
	
	public double calculateBill(Customer customer)
	{
		if(isFirstCustomer(customer))
		{
			return 0.0;
		}
		if(customer.distance()<=4)
		{
			return 80.0;
		}
		return 80 + (customer.distance() - 4)*6;
	}
	
	public void printBill(Customer customer)
	{
		double bill = calculateBill(customer);
		System.out.println(customer.customerName()+" Please pay your bill of Rs."+bill);
	}	
}

public class CabCustomerServiceTester 
{
	public static void main(String[] args) 
	{
		CustomerService service = new CustomerService();
		
		Scanner scanner = new Scanner(System.in);
		
		try
		{
			System.out.print("Enter Customer Id :");
			int id = Integer.parseInt(scanner.nextLine());
			
			System.out.print("Enter Customer Name :");
			String name = scanner.nextLine();
			
			System.out.print("Enter pickup Location :");
			String pickupLocation = scanner.nextLine();	
			
			System.out.print("Enter drop Location :");
			String dropLocation = scanner.nextLine();
			
			System.out.print("Enter distance :");
			int distance = Integer.parseInt(scanner.nextLine());
			
			System.out.print("Enter Customer Phone Number :");
			String phone = scanner.nextLine();
			
			Customer customer = new Customer(id, name, pickupLocation, dropLocation, distance, phone);
			service.addCustomer(customer);
			service.printBill(customer);
			
		}
		catch(IllegalArgumentException e)
		{
			System.out.println(e.getMessage());
		}
		finally
		{
		   scanner.close();
		}
	}
}

