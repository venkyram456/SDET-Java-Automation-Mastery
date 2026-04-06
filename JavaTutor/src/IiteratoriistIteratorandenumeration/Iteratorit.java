package IiteratoriistIteratorandenumeration;


import java.util.Enumeration;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.Stack;

public class Iteratorit {

	public static void main(String[] args) {
//		Stack<Integer> list = new Stack<>();
//		list.add(1);
//		list.add(2);
//		list.add(3);
//		list.add(4);
//		
//		Iterator<Integer> it = list.iterator();
//		while(it.hasNext()) {
//			
//			it.next();
//			it.remove();
//			
//		}
//		
//		it.next();
//		it.remove();
//		
//		it.next();
//		it.remove();
//		
//		it.next();
//		it.remove();
		
		
		
		//System.out.println(list);
		
		HashMap<String,String> map = new HashMap<>();
		map.put("1", "venky");
		map.put("2", "monkey");
		map.put("3", "donkey");
		
//		Iterator<String> it = map.keySet().iterator();
//		while(it.hasNext()) {
//			System.out.println(it.next());
//		}
		
		Iterator<String> it = map.values().iterator();
//		while(it.hasNext()) {
//			System.out.println(it.next());
//		}
		
		it.next();
		it.remove();
		
		System.out.println(map);
		
		
		
		
		
		
		
		
		
		
	}

}
