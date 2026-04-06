package Interviewprograms;

import java.util.Scanner;

public class StudentResultBasedOnGradingSystem {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number");
		int grade = sc.nextInt();
		
		if(grade<35) {
			System.out.println("your failed");
		}
		else if(grade==35) {
			System.out.println("you just passed the exam");
		}
		else if(grade<=70) {
			System.out.println("Third class");
		}
		else if(grade<=85) {
			System.out.println("Second class");
		}
			else {
				System.out.println("first class");
			}
		}

	}


