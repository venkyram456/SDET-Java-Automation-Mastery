package IiteratoriistIteratorandenumeration;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

public class Assignment1 {

	public static void main(String[] args) {
		/* Task 1: The "Classic" Filter (Iterator)
           The Scenario: You have a list of prices, but due to a database glitch, some are negative. 
           You need to remove the negative numbers.*/
		
		ArrayList<Double> list = new ArrayList<>(Arrays.asList(10.5, -5.0, 20.0, -1.2, 15.0));
		
		Iterator<Double> it = list.iterator();
		while(it.hasNext()) {
			if(it.next()<0) {
				it.remove();
			}
		}
		
		System.out.println("Final list"+list);

	}

}
