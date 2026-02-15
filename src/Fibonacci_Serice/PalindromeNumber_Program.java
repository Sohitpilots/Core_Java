package Fibonacci_Serice;

import java.util.Scanner;

public class PalindromeNumber_Program 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the number:");
		int num = Integer.parseInt(sc.nextLine());
		int original = num;
		int reverse = 0;
		
		while(num>0)
		{
			int digit = num%10;
			reverse = reverse*10+digit;
			num = num/10;
		}
		if(reverse==original)
		{
			System.out.println("Palindrome Number is "+original);
		}
		else
		{
			System.out.println("Palindrome Number is not "+original);
		}
		sc.close();
	}
}

