package Interviewprograms;

import java.util.HashSet;
import java.util.Set;

public class DuplicatesByUsingSet {

	public static void main(String[] args) {
		String[] names = {"Java", "Selenium", "TestNG", "Java", "Python", "TestNG"};
		Set<String> store = new HashSet<>();
		for (String name : names) {
			if(!store.add(name)) {
		    
		        System.out.println("Duplicate found: " + name);
		    
		}
		}
		

	}

}
