package Fibonacci_Serice;

import java.util.Scanner;

public class PerfectNumber_Program 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the number:");
		int num = Integer.parseInt(sc.nextLine());
		int sum = 0;
		for(int i=1; i<num; i++)
		{
			if(num%i==0)
			{
				sum = sum+i;
			}
		}
		if(sum==num)
		{
			System.out.println(num+" is Perfect Number");
		}
		else
		{
			System.out.println(num+" is not Perfect Number");
		}
		sc.close();
	}
}
