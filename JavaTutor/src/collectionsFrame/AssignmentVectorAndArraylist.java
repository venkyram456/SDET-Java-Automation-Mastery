package collectionsFrame;

import java.util.ArrayList;
import java.util.Vector;

public class AssignmentVectorAndArraylist {

	public static void main(String[] args) {
		 ArrayList<String> fruits = new ArrayList<>();
		 
		 fruits.add("Apple");
		 fruits.add("Banana");
		 fruits.add("Mango");
		 
		 Vector<String>  veg = new Vector<>();
		 
		 veg.add("Potato");
		 veg.add("Onion");
		 veg.add("Tomato");
		 
		 fruits.addAll(veg);
		 
		 veg.clear();
		 
		 System.out.println(veg.isEmpty());
		 
		 System.out.println(fruits);

	}

}
