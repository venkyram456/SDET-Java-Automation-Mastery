package collectionsFrame;

import java.util.Scanner;
import java.util.Stack;



public class AssignmentStack1 {

	public static void main(String[] args) {
		   Scanner sc = new Scanner(System.in);
		   System.out.println("Enter the brackets");
		   String input = sc.nextLine();
		   
		   if(isBalanced(input)) {
			   System.out.println("Balanced");
		   }
		   else {
			   System.out.println("not balanced");
		   }
		   
    }
	
	public static boolean isBalanced(String str) {
		Stack<Character> stack = new Stack<>();
		
		for(char ch : str.toCharArray()) {
			if(ch=='(') {
				stack.push(')');
			}
			else if(ch=='{') {
				stack.push('}');
			}
			else if(ch=='[') {
				stack.push(']');//}])
			}
			else if(stack.empty()|| stack.pop()!=ch) {
				return false;       
			}
			
		}
		return stack.empty();
	}

}
