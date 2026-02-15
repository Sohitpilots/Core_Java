package Fibonacci_Serice;

import java.util.Scanner;

public class StrongNumber_Program 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the number:");
		int num = Integer.parseInt(sc.nextLine());
		int original = num;
		int sum = 0;
		
		while(num>0)
		{
			int digit = num%10; //last number
			sum = sum + factorial(digit);
			num = num/10; // first number
		}
		if(sum==original)
		{
			System.out.println(original+" is Strong Number");
		}
		else
		{
			System.out.println(original+" is Not Strong Number");
		}
		sc.close();
	}
	static int factorial(int n)
	{
		int fact = 1;
		for(int i=1; i<=n; i++)
		{
			fact = fact*i;
			
		}
		return fact;
	}
}
