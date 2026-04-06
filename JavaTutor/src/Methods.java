
public class Methods {
	
	static int currentBalance = 30000;

	public static void main(String[] args) {
		Methods hdfc = new Methods();
		Greetcoustomer();
		hdfc.deposit(2000);
		System.out.println("current balance after deposit :"+hdfc.deposit(2000));
		withdraw(5000);
		System.out.println("current balance after withdraw :"+withdraw(5000));
		System.out.println("Thanks for visiting HDFC banking services");

	}
	
	
	public static void Greetcoustomer() {
		System.out.println("Welcome to HDFC BAnk Services");
	}
	
	public int deposit(int deposit) {
		currentBalance = currentBalance + deposit;
		return deposit;
		
	}
	
	public static int withdraw(int withdraw) {
		currentBalance = currentBalance - withdraw;
		return withdraw;
	}
	

}
