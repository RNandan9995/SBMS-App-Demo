package com.nandan.second;

public class CreditCard implements IPayment {

	@Override
	public boolean processPayment(double billAmt) {
		System.out.println("Credit Card Payment successfully done...");
		return true;
	}
}
