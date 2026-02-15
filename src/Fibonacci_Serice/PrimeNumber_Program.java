package Fibonacci_Serice;

import java.util.Scanner;

public class PrimeNumber_Program 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the number:");
		int num = Integer.parseInt(sc.nextLine());
		boolean isPrime = true;
		
		if(num<=1)
		{
			isPrime = false;
		}
		else
		{
			for(int i=2; i<=num/2; i++)
			{
				if(num%i==0)
				{
					isPrime = false;
					break;
				}
			}
		}
		if(isPrime)
		{
			System.out.println("Prime Number is "+num);
		}
		else
		{
			System.out.println("Prime Number is not "+num);
		}
		sc.close();
	}
}
