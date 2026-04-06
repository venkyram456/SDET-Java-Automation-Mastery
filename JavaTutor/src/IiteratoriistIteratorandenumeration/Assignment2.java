package IiteratoriistIteratorandenumeration;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;

public class Assignment2 {

	public static void main(String[] args) {
		// The "Update & Reverse" (ListIterator)
		
//		LinkedList<String> list = new LinkedList<>(Arrays.asList("alice", "bob", "charlie"));
//		
//		ListIterator<String> lit = list.listIterator();
//		while(lit.hasNext()) {
//			lit.set(lit.next().toUpperCase());
//			}
//		
//		while(lit.hasPrevious()) {
//			System.out.println(lit.previous());
//		}
		
		List<String> list = new ArrayList<>();
		list.add("A");
		list.add("C");
		ListIterator<String> lit = list.listIterator();

//		while(lit.hasNext()) {
//			System.out.println(lit.next());// Moves past "A"
//		}
		lit.next();
		lit.next();
		lit.next();
		lit.add("B");    // Inserts "B" between "A" and "C"

		System.out.println(list); // Output: [A, B, C]
		
		

	}

}
