package switchexpression;

import java.util.Scanner;

public class SwitchExpressionAssignment4 {
	
	/*The Coffee Shop POS (Point of Sale)
Goal: Calculate the final price of a coffee order based on size and any add-ons.*/

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter the size");
		String size = sc.next();
		System.out.println("Do you want ExtraShot");
		boolean wantExtraShot = sc.nextBoolean();
		System.out.println("Do you want OatMilk");
		boolean wantOatMilk = sc.nextBoolean();
		System.out.println(calculatePrice(size,wantExtraShot,wantOatMilk));
		sc.close();
		

	}
	
	public static  double calculatePrice(String size, boolean wantExtraShot, boolean wantOatMilk){
		return switch(size) {
		case "LARGE"->{
			if(wantExtraShot&&wantOatMilk) {
				yield 4.8;
			}
			else {
				yield 5.1;
			}
			
			}
		case "SMALL"->2.50;
		case "MEDIUM"->3.25;
		default->throw new IllegalArgumentException("Unexpected value: " + size);
		};
		
	}

}
