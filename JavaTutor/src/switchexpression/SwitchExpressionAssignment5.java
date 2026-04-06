package switchexpression;

import java.util.Scanner;

public class SwitchExpressionAssignment5 {

	public static void main(String[] args) {
		// The "Pattern Matching" Sneak Peek ,return based on the data type
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the input");
		
		System.out.println(checkType("venky"));
		
		

	}
	
	public static String checkType(Object obj) {
		return switch(obj) {
		case Integer i->"This is a number: "+obj;
		case String s->"This is text: " +obj;
		case Boolean b->"This is a true/false: " +obj;
		default -> throw new IllegalArgumentException("Unexpected value: " + obj);
	    
		
		
		};
	}

}
