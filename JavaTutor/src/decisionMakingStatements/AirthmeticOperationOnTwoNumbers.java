package decisionMakingStatements;

import java.util.Scanner;

public class AirthmeticOperationOnTwoNumbers {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter first number");
		int firstNumber = sc.nextInt();
		sc.nextLine();
		System.out.println("Enter second number");
		int secondNumber = sc.nextInt();
		sc.nextLine();
		System.out.println("Enter the operator");
		char operator = sc.next().charAt(0);
		int result = 0;
		switch(operator) {
		case '+':
			 result = firstNumber+secondNumber;
			System.out.println("Arthametic operation on two number is : "+result);
			break;
		case '-':
			 result = firstNumber-secondNumber;
			System.out.println("Arthametic operation on two number is : "+result);
			break;
		case '*':
			 result = firstNumber*secondNumber;
			System.out.println("Arthametic operation on two number is : "+result);
			break;
		case '/':
			 result = firstNumber/secondNumber;
			System.out.println("Arthametic operation on two number is : "+result);
			break;
		case '%':
			 result = firstNumber%secondNumber;
			System.out.println("Arthametic operation on two number is : "+result);
			break;
			default:{
				System.out.println("invalid operator");
			}
		}
	}

}
