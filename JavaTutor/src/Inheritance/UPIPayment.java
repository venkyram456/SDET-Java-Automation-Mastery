package Inheritance;

public class UPIPayment extends BasicPayment {
	
	public void process() {
		super.process();
		System.out.println("Processing UPI transaction: $100");
	}

}
