package Fibonacci_Serice;

import java.util.Scanner;

public class ReverseNumber_Program 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter the number:");
		int num = Integer.parseInt(sc.nextLine());
		int reversed = 0;
		
		while(num>0)
		{
			int digit = num%10;
			reversed = reversed*10+digit;
			num = num/10;
		}
		System.out.println("Reverse Number:"+reversed);
		sc.close();
	}
}
