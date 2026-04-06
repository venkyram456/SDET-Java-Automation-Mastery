package stringMethodsAssignment;

import java.util.Arrays;
import java.util.Scanner;

public class Assignment6 {

	public static void main(String[] args) {
		// java program to modify the string ,change odd words to upper case and reverse the even words
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the string");
		String input = sc.nextLine();
		String input1[] = input.split(" ");
		System.out.print(Arrays.toString(input1));
		System.out.println(input1.length);
		
		for(int i=0;i<input1.length;i++) {
			if(i%2==0) {
				String upper = input1[i].toUpperCase();
				System.out.print(upper + " ");
				
			}
			else {
				char reverse[] = input1[i].toCharArray();
				for(int j=reverse.length-1;j>=0;j--) {
					System.out.print(reverse[j]);
				}
				if(i<input1.length-1)
				{
				System.out.print(" ");
				}
				}
			
		}
			}
}
		
		
		
		
		

	


