package decisionMakingStatements;

import java.util.Scanner;

public class Assignment2 {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter the marks");
		int marks = sc.nextInt();
		if(marks<35) {
			System.out.println("fail");
		}
		else if(marks==35) {
			System.out.println("pass");
		}
		else if(marks<=75) {
			System.out.println("third class");
		}
		else if(marks<=85) {
			System.out.println("second class");
		}
		else {
			System.out.println("first class");
		}
	}

}
