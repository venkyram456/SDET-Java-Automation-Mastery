package switchexpression;

import java.util.Scanner;

public class NormalSwitchAssignment2 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter first number");
		int firstNumber = sc.nextInt();
		sc.nextLine();
		System.out.println("Enter second number");
		int secondNumber = sc.nextInt();
		sc.nextLine();
		System.out.println("Enter operater");
		String operator = sc.nextLine();
        switch(operator) {
		case "+":
			System.out.printf("calculation for first number: %d and second number %d is %d",firstNumber,secondNumber,(firstNumber+secondNumber));
			break;

		case "-":
			System.out.printf("calculation for first number: %d and second number %d is %d",firstNumber,secondNumber,(firstNumber-secondNumber));
			break;

		case "*":
			System.out.printf("calculation for first number: %d and second number %d is %d",firstNumber,secondNumber,(firstNumber*secondNumber));
			break;

		case "/":
			System.out.printf("calculation for first number: %d and second number %d is %d",firstNumber,secondNumber,(firstNumber/secondNumber));
			break;

		case "%":
			System.out.printf("calculation for first number: %d and second number %d is %d",firstNumber,secondNumber,(firstNumber%secondNumber));
			break;

		default:
			System.out.println("Invalid operator");
			break;
		}




	}


}
