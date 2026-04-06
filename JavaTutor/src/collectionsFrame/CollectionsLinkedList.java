package collectionsFrame;

import java.util.*;

public class CollectionsLinkedList {

	public static void main(String[] args) {
		
		LinkedList<String> list = new LinkedList<>();
		List<String> list1 = new LinkedList<>();
		Deque<String> list2 = new LinkedList<>();
		Queue<String> list3 = new LinkedList<>();
		
		list.add("venky");
		list.add("batman");
		list.add(0,"noolan");
		
		list1.add("y1");
		list1.add("y2");
		
		list.addAll(list1);
		list.addAll(0, list1);
		list.add(list1.get(0));
		
		list.remove("venky");
		list.remove(2);
		//list.clear();
		
		list1.set(0, "y0");
		
		list.contains("venky");
		list.containsAll(list1);
		
		list.get(0);
		
		

	}

}
