package Polymorpism;

public class MethodOverridingCreditCard extends MethodOverridingPayment {
	
	@Override
	public void processPayment(double amount) {
		System.out.println("Processing credit card payment of $[amount]... applying 2% transaction fee.");
	}

	
}
