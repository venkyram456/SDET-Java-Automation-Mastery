package collectionsFrame;

import java.util.*;
import java.util.Map.Entry;


public class CollectionsMap {

	public static void main(String[] args) {
		Hashtable<Integer,String> map = new Hashtable<>();
		
		map.put(10, "jealous");
		map.put(2, "betrayal");
		map.put(5, "cheating");
		
		
		Set<Integer> keys = map.keySet();
		for (Integer key : keys) {
			System.out.println(key);
		}
		
		Collection<String> values = map.values();
		for (String value : values) {
			System.out.println(value);
		}
		
		Set<Integer> keys1 = map.keySet();
		for (Integer key : keys1) {
			System.out.println(key+"----->"+map.get(key));
		}
		
	
		
	
		
		System.out.println(map.containsKey(1));
		
		System.out.println(map);
		map.put(1, "notrust");
		System.out.println(map);
		map.putIfAbsent(1, "safetynet");
		System.out.println(map);
		map.replace(3, "maps");
		
		Set<Entry<Integer,String>> entry = map.entrySet();
		for(Entry<Integer,String> en : entry) {
			Integer key = en.getKey();
			String value = en.getValue();
			System.out.println(key+"------>"+value);
		}
		System.out.println(map.get(2));
		
		//12 32 64 128  55&&65
		
		
		System.out.println(map);
		


	}

}
