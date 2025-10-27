package com.nandan.second;

public class DebitCard implements IPayment {

	@Override
	public boolean processPayment(double billAmt) {
		System.out.println("Debit card payment successfully done...");
		return true;
	}
}
