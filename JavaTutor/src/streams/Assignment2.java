package streams;

import java.util.Arrays;

public class Assignment2 {

	public static void main(String[] args) {
		/*From an array of integers, select the even ones, calculate their squares, and print them in
		increasing order. Also show how many numbers met the criteria.

		Input: int[] numbers = {3, 6, 1, 8, 5, 10, 7};
		Output:
        
        36
        64
        100
        count = 3
*/
		
		Integer[] numbers = {3, 6, 1, 8, 5, 10, 7};
		
				
				 
			
				
				
			
		int count = (int) Arrays.stream(numbers).filter(t ->t%2==0).map(t -> t*t).sorted().peek(System.out::println).count();
		System.out.println("numbers met the criteria "+count);
		
		
	}

}
