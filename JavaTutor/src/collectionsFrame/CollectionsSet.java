package collectionsFrame;

import java.util.*;

public class CollectionsSet {

	public static void main(String[] args) {
		Set<Integer> set = new HashSet<>();
		set.add(10);
		set.add(2);
		set.add(5);
		set.add(85);
		
		
		
		for (Integer integer : set) {
			//System.out.println(integer);
		}
		
		//System.out.println(set);
		
		LinkedHashSet<String> ll = new LinkedHashSet<>();
		ll.add("venky");
		ll.add("vikram");
		ll.add("vm");
		
		
		
		
		//System.out.println(ll.reversed());
		
		TreeSet<Integer> tr = new TreeSet<>();
		tr.add(9);
		tr.add(10);
		tr.add(2);
		
		
		
		System.out.println(tr);
		

	}

}
