package Fibonacci_Serice;

import java.util.Scanner;

public class SumOfDivisors_Program 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter the number:");
		int num = Integer.parseInt(sc.nextLine());
		int sum = 0;
		
		for(int i=1; i<=num; i++)
		{
			if(num%i == 0) {
				sum = sum+i;
			}
		}
		System.out.println("Sum of divisors:"+sum);
		sc.close();
	}
}
