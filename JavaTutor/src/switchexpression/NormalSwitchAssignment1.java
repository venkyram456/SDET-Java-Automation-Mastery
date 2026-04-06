package switchexpression;

import java.util.Scanner;

public class NormalSwitchAssignment1 {

	public static void main(String[] args) {
		System.out.println("Enter the day number");
		Scanner sc = new Scanner(System.in);
		int num = sc.nextInt();
		switch(num) {
		case 1:
			System.out.println("its Monday");
			break;
		case 2:
			System.out.println("its Tuesday");
			break;
		case 3:
			System.out.println("its wednesday");
			break;
		case 4:
			System.out.println("its thursday");
			break;
		case 5:
			System.out.println("its firday");
			break;
		case 6:
			System.out.println("its Saturday");
			break;
		case 7:
			System.out.println("its Sunday");
			break;
			
		
		}

	}

}
