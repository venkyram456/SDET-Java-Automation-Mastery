package lambaexpressions;


import java.util.*;

public class Assignment3 {

	public static void main(String[] args) {
		List<Integer> number = new ArrayList<>(Arrays.asList(2,4,6));
		number.replaceAll(n-> n*10);
		System.out.println(number);
	}

}
