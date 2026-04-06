package methodreference;

import java.util.Arrays;
import java.util.List;

public class Assignment1 {

	public static void main(String[] args) {
		List<Integer> num = Arrays.asList(10,20,30,40,50);
		
		num.forEach(System.out::println);

	}

}
