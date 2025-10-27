package com.nandan.second;

public class PaymentService {

	private IPayment payment;

	// Constructor Injection
	public PaymentService(IPayment payment) {
		this.payment = payment;
	}
	
	public PaymentService() {
		// TODO Auto-generated constructor stub
	}

	//Setter Injection
	public void setPayment(IPayment payment) {
		this.payment=payment;
	}

	public void doPayment(double billAmt) {
		boolean status = payment.processPayment(billAmt);
		if (status) {
			System.out.println("Print Receipt");
		} else {
			System.out.println("Payment Decline");
		}
	}

}
