package StringArrayLogical;

import java.util.Scanner;

@FunctionalInterface
interface Predictable
{
     boolean verify(Integer num);
}
public class Test
{
	public static void main(String[] args)
	{
		 Scanner sc = new Scanner(System.in);
		 Predictable p1 = num -> num%2==0;
		 
		 System.out.println("Enter a number :");
		 int no = Integer.parseInt(sc.nextLine());
		 System.out.println("Is number "+no+" even number "+p1.verify(no));
		 sc.close();
	}
}
