package com.codegnan.javaapp06022026.banking;

import com.codegnan.javaapp06022026.customexception.InsufficientBalanceException;

public class BankingOperations {
	public double withdraw(double currentBalance, int withdrawalAmount) throws InsufficientBalanceException {
		if(withdrawalAmount > currentBalance) {
			InsufficientBalanceException insufficientBalanceException = new InsufficientBalanceException();
			
			throw insufficientBalanceException;
		}else {
			currentBalance -= withdrawalAmount;
		}
		return currentBalance;
	}
}