package Fibonacci_Serice;

public class Fibonacci_Program 
{
	public static void main(String[] args) 
	{
		int n = 10;
		int first = 0, second = 1;
		
		System.out.println("Fibonacci Series:"+first+", "+second);
		
		for(int i=2; i<n; i++)
		{
			int next = first+second;
			System.out.println(" "+next);
			first=second;
			second=next;
		}
		
	}

}
