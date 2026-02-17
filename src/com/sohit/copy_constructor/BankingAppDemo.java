package com.sohit.copy_constructor;

public class BankingAppDemo 
	{
		private String accountHolderName;
		private double principalAmount;
		private double timeInMonths;
		private double interestRate;
		private double finalAmount;
	
		//parameterized constructor
		public BankingAppDemo(String accountHolderName, double principalAmount, double timeInMonths)
		{
			this.accountHolderName = accountHolderName;
			this.principalAmount = principalAmount;
			this.timeInMonths = timeInMonths;
			this.interestRate = determineInterestRate(timeInMonths);
			this.finalAmount = principalAmount;
		}

		//copy constructor
		public BankingAppDemo(BankingAppDemo obj)
		{
			double interest = calculateInterest();
			this.accountHolderName = obj.accountHolderName;
			this.principalAmount = obj.principalAmount;
			this.timeInMonths = obj.timeInMonths;
			this.interestRate = determineInterestRate(this.timeInMonths);
			this.finalAmount = this.principalAmount + interest;
		}
		
		public double determineInterestRate(double time)
		{
			if(time <= 1.0)
			{
				return 20.0;
			}
			else if(time <= 1.5)
			{
				return 22.0;
			}
			else
			{
				return 25.0;
			}
		}
		
		public double calculateInterest()
		{
			return (principalAmount * interestRate * timeInMonths) / 100;
		}
		
		public double getFinalAmount()
		{
			return this.finalAmount;
		}
		
		public String toString()
		{
			return "Account Holder: "+accountHolderName+"\nPrincipal Amount:"+principalAmount+"\nTimeInMonths:"+timeInMonths+"\nInterest Rate:"+interestRate+"\nFinal Amount:"+finalAmount+"";
		}
		
	}



