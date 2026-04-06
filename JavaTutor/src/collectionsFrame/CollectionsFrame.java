package collectionsFrame;

import java.util.*;

public class CollectionsFrame {
	
	

	public static void main(String[] args) {
		
		// here we are dealing with vector class
		
		Vector v1 = new Vector();
		v1.add("venkatesh");
		v1.add("Suresh");
		v1.add(0,"Raja");
		v1.add("venkatesh");
		
		Vector v2 = new Vector();
		v2.add("Rocky");
		v2.add("virat");
		
		Vector v3 = new Vector();
		v3.add("virat");
		v3.add("Rocky");
		
		v1.addAll(v2);
		
		System.out.println(v1);
		
		
		
		//System.out.println(v1);
		//v1.set(2, "Surya");
		;
		System.out.println(v1);

	}

}
