package com.prchi;

import com.prchi.IPayment;

public class PaymentService2
{
	
	IPayment paymeent; // 2 classes implement ipayment
	
//public PaymentService2()
//	{
//		System.out.println("Welcome To Payment Service");
//	}
//	
	void fun()
	{
		System.out.println("fun method from Payment_Method");
	}
	
	
	
	
//	public void setPayment(IPayment paymeent)
//	{
//		System.out.println("Setter Called");
//		this.paymeent= paymeent;
//	}
	
	
	public PaymentService2(IPayment pt)
	{System.out.println("1 pram Constructor called");
		paymeent =pt;
	}
	
	
	
	public void dopayment(double amount)
	{
	paymeent.ProcessPayment(amount);
		//paymeent.ProcessPayment(amount);
	}
}

