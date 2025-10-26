package com.prchi;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

//import com.pra.PaymentService2;
//import com.pra.debitit_caardPayment2;

public class Test2
{
	public static void main(String[] args)
	{
		ApplicationContext context = new ClassPathXmlApplicationContext("beans.xml");
		
		PaymentService2 paymentservice = context.getBean(PaymentService2.class); //Return the bean instance that uniquely matches the given object type, if any
		
		
		paymentservice.fun();
		paymentservice.dopayment(1111.11);
		//paymentservice.paymeent= new Credit_cardPayment2();
		
		System.out.println(paymentservice.hashCode());
	}
}
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
//		PaymentService2 paymentservice = new PaymentService2();
		// PaymentService2 paymentservice = new  PaymentService2(new debitit_caardPayment2());
		 
		// paymentservice.paymeent = new debitit_caardPayment2();
		// paymentservice.paymeent = new  Credit_cardPayment2();
		 
		// 
		
//		paymentservice.setPayment(new debitit_caardPayment2( )  );
		//paymentservice.setPayment(new Credit_cardPayment2( )  );
//		paymentservice.dopayment(2222);
//	}
//
//
//}
