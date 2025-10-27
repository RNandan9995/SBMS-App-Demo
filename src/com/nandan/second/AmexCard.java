package com.nandan.second;

public class AmexCard implements IPayment {
	@Override
	public boolean processPayment(double billAmt) {
		System.out.println("Amex Card Payment successfully done...");
		return true;
	}
}
