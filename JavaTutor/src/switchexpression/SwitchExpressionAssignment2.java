package switchexpression;

import java.util.Scanner;

public class SwitchExpressionAssignment2 {
       //Student Grade Feedback System
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your grade");
		char grade = sc.next().charAt(0);
		System.out.println("Enter your HonorsClass");
		boolean isHonorsClass = sc.nextBoolean();
		System.out.println(getFeedback(grade,isHonorsClass));
		
		
	}
	
	public static String getFeedback(char grade, boolean isHonorsClass) {
		
		return switch(grade) {
		case 'A','B'->{
			if(isHonorsClass) {
				yield "Excellent work! Extra credit applied for Honors.";
			}
			else {
				yield "Excellent work!";
			}
		}
		case 'C'->"Good effort.";
		case 'D','F'->"Please schedule a meeting.";
		default -> throw new IllegalArgumentException("Unexpected value: " + grade);
		};
		
		
	}
}
