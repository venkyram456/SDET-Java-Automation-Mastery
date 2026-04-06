package collectionsFrame;

import java.util.ArrayList;
import java.util.Arrays;

public class CollectionArrayList {

	public static void main(String[] args) {
		Integer[] fi = new Integer[] {1,2,3,4,5};
		ArrayList ar = new ArrayList(200);
		ar.add("v1");
		ar.add("v3");
		ar.add(1,"v2");
		
		ArrayList c1 = new ArrayList();
		c1.add("f1");
		c1.add("f2");
		
		ar.addAll(c1);
		ar.add(c1.get(0));
		
		
		
		
		
		ar.remove(0);
		ar.add("v3");
		ar.removeAll(c1);
		ar.clear();
		
		ar.get(0);
		
		ar.set(0, "venky");
		
		ar.contains("v2");
		ar.containsAll(c1);
		
		ar.size();
		ar.indexOf("v1");
		ar.lastIndexOf("v1");
		System.out.println(ar.isEmpty());
		
	}

}
