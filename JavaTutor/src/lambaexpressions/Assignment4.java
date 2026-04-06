package lambaexpressions;

import java.util.*;

public class Assignment4 {

	public static void main(String[] args) {
		List<String> fruits = Arrays.asList("Apple","Banana","Cherry");
		fruits.forEach(f->{
		int i = 20;
		System.out.print(f+" ");
		if(i>10) 
			System.out.println("it is big number");
		else 
			System.out.println("it is small number");
		
		
		});
		

	}

}
