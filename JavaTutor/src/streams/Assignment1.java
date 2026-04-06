package streams;

import java.util.Arrays;
import java.util.List;

public class Assignment1 {

	public static void main(String[] args) {
		/*From a list of employee names, find those with at least 5 characters. Convert them to uppercase
		and arrange them alphabetically then print them.
		Input: List<String> employees = Arrays.asList("John", "Alexandra", "Ben", "David", "Christina", "Amy");
		Output:
       
			ALEXANDRA
			CHRISTINA
			DAVID*/
		
		List<String> employees = Arrays.asList("John", "Alexandra", "Ben", "David", "Christina", "Amy");
	
		employees.stream().filter(t->t.length()>=5).sorted().forEach(u->System.out.println(u.toUpperCase()));
		

		
	}

}
