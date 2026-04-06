package decisionMakingStatements;

import java.util.Scanner;

public class Assignment5 {
	
	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter the first number");
		int firstNumber = sc.nextInt();
		System.out.println("Enter the second number");
		int secondNumber = sc.nextInt();
		System.out.println("Enter the operator");
		char operator = sc.next().charAt(0);
		double result = 0;
		
		
		switch(operator) {
		case '+':
			result = firstNumber+secondNumber;
			System.out.println(result);
			break;
		case '-':
			result = firstNumber-secondNumber;
			System.out.println(result);
			break;
		case '*':
			result = firstNumber*secondNumber;
			System.out.println(result);
			break;
		case '/':
			result = firstNumber/secondNumber;
			System.out.println(result);
			break;
		case '%':
			result = firstNumber%secondNumber;
			System.out.println(result);
			break;
			default:{
			System.out.println("invalid operator");	
			
		}
		}
	
		
	}

}
