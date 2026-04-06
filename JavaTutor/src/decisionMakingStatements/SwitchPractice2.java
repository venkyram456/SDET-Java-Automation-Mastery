package decisionMakingStatements;

import java.io.Reader;
import java.util.*;

public class SwitchPractice2 {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter first number");
		double firstNumber = scanner.nextDouble();
		System.out.println("Enter second number");
		double secondNumber= scanner.nextDouble();
		System.out.println("Enter the operator");
		char operator = scanner.next().charAt(0);
		double result;
		switch(operator){
		case '+':
			result = firstNumber+secondNumber;
			System.out.printf("Addition of two numbers is %.1f",+result);
			break;
		case '-':
			result = firstNumber-secondNumber;
			System.out.printf("subtraction of two numbers is %.1f",result);
			break;
		case '*':
			result = firstNumber*secondNumber;
			System.out.printf("Multiplication of two numbers is %.1f",result);
			break;
		case '/':
			result = firstNumber/secondNumber;
			System.out.printf("Division of two number is %.1f",result);
		case '%':
			result = firstNumber%secondNumber;
			System.out.printf("Modulus of two numbers is %.1f",result);
			break;
		default:
			System.out.println("Invalid operator");
			break;


		}
		scanner.close();
	}

}
