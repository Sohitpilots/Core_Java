package Fibonacci_Serice;

import java.util.Scanner;

public class ArmstrongNumber_Program 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the number:");
		int num = Integer.parseInt(sc.nextLine());
		int original = num;
		int sum = 0;
		int digits = String.valueOf(num).length();
		
		while(num>0)
		{
			int digit = num%10;
			sum += Math.pow(digit, digits);
			num = num/10;
		}
		if(sum==original)
		{
			System.out.println("Armstrong Number is "+original);
		}
		else
		{
			System.out.println("Armstrong Number is not "+original);
		}
		sc.close();
	}
}
