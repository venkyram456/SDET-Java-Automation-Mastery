package collectionsFrame;

import java.util.Arrays;
import java.util.*;

public class Assignment6 {

	public static void main(String[] args) {
		LinkedList<String> list = new LinkedList<>(Arrays.asList("Apple", "Banana", "Cherry", "Date", "Elderberry"));
		
		System.out.println(list);
		
		int j = list.indexOf("Cherry");
		
		if(list.contains("Cherry")) {
			list.set(j, "Blueberry");
		}
		
		System.out.println(list);
	}

}
