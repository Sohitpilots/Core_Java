package com.sohit.copy_constructor;

import java.util.Scanner;

public class BankingAccountDemo 
{
	public static void main(String[] args) 
	{
			Scanner sc = new Scanner(System.in);
			
			System.out.print("Enter Account Holder Name:");
			String name = sc.nextLine();
			
			System.out.print("Enter Principal Amount:");
			double principal = Double.parseDouble(sc.nextLine());
			
			System.out.print("Enter Time in Months:");
			double time = Double.parseDouble(sc.nextLine());
			
			BankingAppDemo originalAccount = new BankingAppDemo(name, principal, time);
			
			BankingAppDemo updateAccount = new BankingAppDemo(originalAccount);
			double interestAdd = updateAccount.calculateInterest();
			
			System.out.println("\n---Original Account Details---");
			System.out.println(originalAccount);
			
			System.out.println("\n---Update Account Details---");
			System.out.println(updateAccount);
			System.out.println("Interest Add:"+interestAdd);
			System.out.println("Final Amount:"+updateAccount.getFinalAmount());
			sc.close();
		}

	}


