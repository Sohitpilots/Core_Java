package Fibonacci_Serice;

import java.util.Scanner;

public class AddUntilOneDigit_Program 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter the number:");
		int num = Integer.parseInt(sc.nextLine());
		
		while(num>=10)
		{
			int sum = 0;
			while(num>0)
			{
				sum += num%10;
				num = num/10;
			}
			num = sum;
		}
		System.out.println("Digital root:"+num);
		sc.close();
	}
}
