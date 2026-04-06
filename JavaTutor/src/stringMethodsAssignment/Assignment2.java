package stringMethodsAssignment;

import java.util.*;

public class Assignment2 {

	public static void main(String[] args) {
		// java program to count number of occurrences of a given characters in string
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the text");
		
		
		String input = sc.nextLine();
		
char ac[] = input.trim().toCharArray();
		
		//System.out.print(ac.length);
		
		int count = 0;
		
		for(int i=0;i<ac.length;i++) {
			if(ac[i]=='l') {
				count++;
			}
			
		}
		System.out.println(count);

	}

}
