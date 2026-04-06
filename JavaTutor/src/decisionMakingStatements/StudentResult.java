package decisionMakingStatements;

import java.util.*;

public class StudentResult {

	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter your marks");
		int marks = scanner.nextInt();
		//scanner.nextLine();
		if (marks<35) {
			System.out.println("you failed the exam");
		}else if(marks==35) {
			System.out.println("you just passed the exam");
		}else if(marks<=70) {
			System.out.println("Third class");
		}else if(marks<=85) {
			System.out.println("second class");
		}else if(marks>85) {
			System.out.println("First class");
		}

		
				}
			}
			
			

