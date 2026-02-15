package Fibonacci_Serice;

import java.util.Scanner;

public class CountDigitsNumber_Program 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter the number:");
		int num = Integer.parseInt(sc.nextLine());
		int count = 0;
		if(num==0)
		{
			count = 1;
		}
		else
		{
			if(num<0) {
				num = -num;
			}
			
		  while(num>0)
		  {
			 count++;
			 num = num/10;
		  }
		}
		System.out.println("Number of digits:"+count);
		sc.close();
	}
}
