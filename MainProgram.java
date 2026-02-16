package com.codegnan.javaapp06022026.program;

import com.codegnan.javaapp06022026.banking.BankingOperations;
import com.codegnan.javaapp06022026.customexception.InsufficientBalanceException;

public class MainProgram {
	public static void main (String[] args) {
		BankingOperations bankingOperations = new BankingOperations();
		System.out.println("Main Started");
		
		try {
			double availableBalance = bankingOperations.withdraw(1000, 5000);
			//double availableBalance = bankingOperations.withdraw(10000, 5000);
			System.out.println("Transaction Successfull.");
			System.out.println("CurrentBalance = INR " + availableBalance);
		}catch(InsufficientBalanceException insufficientBalanceException) {
			//insufficientBalanceException.printStackTrace();
			
			System.out.println(insufficientBalanceException.getMessage());
		}
		System.out.println("Main Ended");
	}
}