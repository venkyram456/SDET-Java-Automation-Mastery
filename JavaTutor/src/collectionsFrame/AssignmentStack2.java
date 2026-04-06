package collectionsFrame;

import java.util.Scanner;
import java.util.Stack;

public class AssignmentStack2 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the name");
		String nm = sc.nextLine();
		Stack<Character> name = new Stack<>();
		
		for (int i = 0; i < nm.length(); i++) {
			name.push(nm.charAt(i));
			
		}
		
		while(!name.empty()) {
			System.out.print(name.pop());
		}
		

	}

}
