package Polymorpism;

public class MethodOverridingPayPal extends MethodOverridingCreditCard {
	
	@Override
	public void processPayment(double amount) {
		System.out.println("Processing PayPal payment of $[amount]... redirecting to PayPal login.");
	}


}
