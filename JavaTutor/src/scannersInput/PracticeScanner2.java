package scannersInput;
import java.util.Scanner;
public class PracticeScanner2 {

	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter first number?");
		int firstNumber = scanner.nextInt();
		System.out.println("Enter second number?");
		int secondNumber = scanner.nextInt();
		System.out.printf("Sum of the two is %d%n",firstNumber+secondNumber);
		float avarage = secondNumber/firstNumber;
		System.out.printf("Avarage of two numbers is %.2f%n",avarage);

	}

}
