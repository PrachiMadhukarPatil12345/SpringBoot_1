package com.prchi;

import com.prchi.IPayment;

public class Credit_cardPayment2 implements IPayment
{
	
//	public Credit_cardPayment2()
//	{
//		System.out.println("Credit_cardPayment2 constuctor");
//	}
//	
	@Override
	public void ProcessPayment(double amount)
	{
		System.out.println("  ProcessPayment via Credit-card  : " +"Credit card Rs = " + " " +amount);
	
	}
	
	
}

