package IiteratoriistIteratorandenumeration;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.ListIterator;

public class ListIteratorit {

	public static void main(String[] args) {
		
		ArrayList<String> ar = new ArrayList<>();
		ar.add("venky");
		ar.add("tiger");
		ar.add("donkey");
		ar.addLast("lion");
		ar.add("bear");
		ar.add("Arjun");
		
		ListIterator<String> lit = ar.listIterator();
		while(lit.hasNext()) {
			System.out.println(lit.next());
		}
		
		
		
		lit.add("add");
		System.out.println("");
		
//		while(lit.hasPrevious()) {
//			System.out.println(lit.previous());
//		}
		
		//lit.remove();
		System.out.println();
		System.out.println(ar);
		
		

	}

}
