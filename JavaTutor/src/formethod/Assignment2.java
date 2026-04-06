package formethod;

import java.util.*;

public class Assignment2 {

	public static void main(String[] args) {
		// program to print cheap and expensive item 
		
		Map<String,Integer> item = new HashMap<>();
		item.put("Applne", 80);
		item.put("Grapes", 65);
		item.put("Orange", 50);
		item.put("Banana", 45);
		
		item.forEach((k,v)->{
		if(v>50) {
			System.out.println(k+"is expensive");
		}
		else {
			System.out.println(k+"is cheap");
		}
		});

	}

}
