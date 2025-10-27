package com.nandan.second;

public class Payment {

	public static void main(String[] args) {

		IPayment p = new CreditCard();
		IPayment p1 = new DebitCard();
		
		//Constructor Injection
		PaymentService ps1 = new PaymentService(p);
		
		//Setter Injection
		ps1.setPayment(p1);
		
		ps1.doPayment(425.336);
		
		
		
		
		
	}
}
