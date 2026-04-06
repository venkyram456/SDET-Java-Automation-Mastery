package decisionMakingStatements;

import java.util.*;

public class IfAndIfElse {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter the number");
		int number = scanner.nextInt();
		if(number%2==0) {
            System.out.println("Number is even");
	}else {
		System.out.println("Number is odd");
	}

}
}
