package com.constructor;
import java.util.Scanner;
public class BankProcessor {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		System.out.print("Enter Accountnumber:");
		int Accountnumber=sc.nextInt();
		sc.nextLine();
		
		System.out.print("Enter AccountHolder:");
		String AccountHolder=sc.nextLine();
		
		System.out.print("Enter Balance:");
		double Balance=sc.nextDouble();
		
		BankAccount b=new BankAccount(Accountnumber,AccountHolder,Balance);
		
		System.out.println("Account Number:"+b.getAccountnumber());
		System.out.println("Account Holder:"+b.getAccountHolder());
		System.out.println("Current balance:"+b.getBalance());
		
		System.out.println("Enter Deposit:");
		double Depositamount=sc.nextDouble();
	    b.Deposit(Depositamount);
	    
		System.out.println("Enter Withdraw:");
		double Withdrawamount=sc.nextDouble();
		b.withdraw(Withdrawamount);
		
		System.out.println("Updated balance:"+b.getBalance());
		sc.close();
		
	}

}
