package collectionsFrame;

import java.util.ArrayDeque;
import java.util.PriorityQueue;
import java.util.Queue;

public class Assignment8 {
	
	//Create a program that simulates a Customer Service Line

	public static void main(String[] args) {
		Queue<String> coustomer = new ArrayDeque<>();
				coustomer.offer("Alice");
				coustomer.offer("Bob");
				coustomer.offer("Charlie");
				coustomer.offer("David");
				coustomer.offer("Eve");

				System.out.println(coustomer.peek());
				
				System.out.println("The coustomer "+coustomer.poll()+" as been served and left the line");
				System.out.println("The coustomer "+coustomer.poll()+" as been served and left the line");
				
				if(!coustomer.isEmpty()) {
					System.out.println("The remaining number of people in line"+coustomer);
				}
	}

}
