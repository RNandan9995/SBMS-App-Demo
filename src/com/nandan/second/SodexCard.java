package com.nandan.second;

public class SodexCard implements IPayment {

	@Override
	public boolean processPayment(double billAmt) {
		System.out.println("Sodex card payment successfully done...");
		return true;
	}
}
