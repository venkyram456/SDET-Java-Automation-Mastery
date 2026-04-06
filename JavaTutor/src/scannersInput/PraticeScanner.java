package scannersInput;
import java.util.*;
public class PraticeScanner {
	
	

	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		System.out.println("What is ur name?");
		String name = scanner.nextLine();
		System.out.println("Whats your age?");
		int age = scanner.nextInt();
		scanner.nextLine();
		System.out.println("Which class your studying");
		String grade = scanner.nextLine();
		

	}

}
