package com.codegnan.javaapp06022026.customexception;

//import java.lang.Exception;

public class InsufficientBalanceException extends Exception {
//public class InsufficientBalanceException extends RunTimeException {
	@Override
	public String getMessage() {
		return "Sorry user you have insufficient balance.";
	}
}