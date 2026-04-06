package collectionsFrame;

import java.util.ArrayList;

public class AssignmentArrayList1 {

	public static void main(String[] args) {
		
		ArrayList<String> name = new ArrayList<>();
		name.add("Alice");
		name.add("Bob");
		name.add("Charlie");
		name.add("David");
		name.add("Eve");
		
		name.remove("Charlie");
		
		name.set(2, "Dave");
		
		System.out.println("Is Alice invited? "+name.contains("Alice"));
		
        for (String nameList : name) {
			System.out.println(nameList);
		}

	}

}
