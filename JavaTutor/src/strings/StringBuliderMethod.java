package strings;

import java.util.Scanner;

public class StringBuliderMethod {

	public static void main(String[] args) {
		// java program to modify the string ,change odd words to upper case and reverse the even words
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the string");
		String input = sc.nextLine();
		String input1[] = input.split(" ");
		
		for(int i =0;i<input1.length;i++) {
			if(i%2==0) {
				String upper = input1[i].toUpperCase();
				System.out.print(upper + " ");
			}
			else {
				StringBuilder sb = new StringBuilder(input1[i]);
				System.out.print(sb.reverse().toString());
			}
			if(i<input1.length-1) {
				System.out.print(" ");
			}
		}

	}

}
