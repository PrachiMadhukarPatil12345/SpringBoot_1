package com.prchi;

import com.prchi.IPayment;

public class debitit_caardPayment2  implements IPayment
{
	
//	public debitit_caardPayment2()
//{
//		System.out.println("debitit_caardPayment2 constructor");
//	}

	
	
	@Override
	public void ProcessPayment(double amount)
	{
	    System.out.println("  ProcessPayment via debit-card  : " +"debit card Rs = " + " " +amount);

	}
	
}


