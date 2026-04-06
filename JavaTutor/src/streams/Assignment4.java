package streams;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Set;

public class Assignment4 {

	public static void main(String[] args) {
		/*From two lists of fruits, find the common elements and list them in reverse alphabetical order.
		Input:
			String[] fruits = {"Apple", "Banana", "Avocado", "Mango", "Apricot"];
			Set<String> favoriteFruits = Set.of(Mango", "Papaya", "Avocado");
					Output:

						Mango
						Banana
						Avocado*/
		
		String[] fruits = {"Apple", "Banana", "Avocado", "Mango", "Apricot"};
		Set<String> favoriteFruits = Set.of("Mango", "Papaya", "Avocado");
		
			 
				 
			
		
		Arrays.stream(fruits).filter(t->favoriteFruits.contains(t)).sorted(Comparator.reverseOrder()).forEach(System.out::println);
		
		

		
		
	}

}
