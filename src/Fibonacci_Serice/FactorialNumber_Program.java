package Fibonacci_Serice;

import java.util.Scanner;

public class FactorialNumber_Program 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the number:");
		int num = Integer.parseInt(sc.nextLine());
		long fact = 1;
		
		for(int i=1; i<=num; i++)
		{
			fact = fact*i;
		}
		System.out.println(num+"! = " +fact);
		sc.close();
	}
}
