package streams;
import java.util.Arrays;

public class StreamOperations {

	public static void main(String[] args) {
		//List<Integer> number = List.of(1,2,3,4,5,6,7,8,9,10);
		
		Integer numm[] = {4,1,2,3,5,6,7,8,9,10};
		
		
				
				 
			
				 
			
	
			
	
		

			
		long count = Arrays.stream(numm)
				.filter(t->  t%2==0)
				.sorted()
				.map(t -> {
					String s = "";
					for (int i = 1; i<=t; i++) {
						 s += "*";
					}
					return s;
				})
				.peek(System.out::println)
				.count();
		System.out.println("number of even numbers "+count);
		
	}

}
