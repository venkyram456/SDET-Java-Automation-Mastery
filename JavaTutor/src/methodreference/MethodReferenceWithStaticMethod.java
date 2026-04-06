package methodreference;

import java.util.*;
import java.util.Arrays;

public class MethodReferenceWithStaticMethod {

	public static void main(String[] args) {
		List<String> names = Arrays.asList("venky","venu","prajwal","naveen");
		names.forEach(MethodReferenceWithStaticMethod::greet);
		
	}
	
	public static void greet(String name) {
		System.out.println(" Hello "+name+" welcome ");
	}
	
	

}
