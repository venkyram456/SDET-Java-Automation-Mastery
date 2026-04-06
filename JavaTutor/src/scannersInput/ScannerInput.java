package scannersInput;
import java.util.Scanner;

public class ScannerInput {

	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		System.out.println("Hi\nHow are you\nHow i can help you?");
		String welcoming = scanner.nextLine();
		System.out.println("Can you conform ur last 4 digits of ur atm card number?");
		int atmPINConformation = scanner.nextInt();
		scanner.nextLine();
		System.out.printf("Here is your Current Balance for atm last 4 digits %d is :  %d\nIs there anything to know%n",atmPINConformation,45678);
		//System.out.println("Is there anything to know");
		String lastTanscation = scanner.nextLine();
		System.out.printf("your last transction is : %.2f\nIs there anything to know%n",500.50);
		String atmPinChange = scanner.nextLine();
		System.out.printf("Please enter the atm pin number you want to change");
		int pinchanged = scanner.nextInt();
		scanner.nextLine();
		System.out.printf("Atm pin changed successfully to : %d\nIs there anything to know",pinchanged);
		scanner.nextLine();
		String loanStatus = scanner.nextLine();
		System.out.println("your loan is in pending status");
		
	}

}
