package streams;

import java.util.Arrays;
import java.util.Comparator;

public class Assignment3 {
	public static void main(String[] args) {
		/*Input: String sentence = "Our channel provides Amazing Automation content for Java and Selenium learners and professionals";

		Output:

		dna - 3
		dna - 3
		gnizama - 7
		noitamotua - 10*/
		
		//String wor = "venky\nBatman\nBruseWyne";
		
		 String sentence = "Our channel provides Amazing Automation content for Java and Selenium learners and professionals";
		
		String wor[] = sentence.split(" ");
		
		Arrays.stream(wor)
		.filter(w->w.toLowerCase()
	    .startsWith("a"))
		.map(r->new StringBuilder(r).reverse().toString())
		.sorted(Comparator.comparing(String::length))
		.forEach(word->System.out.println(word+" "+word.length()));
	
		

		

	}

}
