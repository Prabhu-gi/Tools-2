package com.nt.netbank;

import java.util.Random;

public class NetBanking {

	
	public String doPayment()
	{
		return "Payment done through netbanking ";
	}
	
	public String checkBalance()
	{
		return "Balance :"+new Random().nextInt(100000);
	}
	
	public String paymentCheck()
	{
		return "Payment successfull";
	}
}
