package Exception;

public class ATMSystem {

	public static void main(String[] args) {
		int currentBalance = 5000;
		
		int withdrawAmount = 7000;
		
		try {
		if(withdrawAmount>currentBalance) {
			throw new InsufficientBalanceException("Payment declined due to insufficent balance");
		}
		System.out.println("Transcation Successful");
		System.out.println("Please collect your cash");
		}
		catch(Exception e) {
			System.out.println(e.getMessage());
			
		}
		finally {
			System.out.println("Thanks for using banking services");
		}
		
	}

}
