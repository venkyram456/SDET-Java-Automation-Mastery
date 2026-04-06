package collectionsFrame;

import java.util.Stack;

public class StackList {

	public static void main(String[] args) {
		Stack<String> n = new Stack<>();
		n.push("venky");
		n.push("monkey");
		n.push("Ram");
		n.push("seetha");
		
		System.out.println(n.pop());
		System.out.println(n);
		System.out.println(n.peek());
		System.out.println(n.search("venky"));
		System.out.println(n.empty());

	}

}
