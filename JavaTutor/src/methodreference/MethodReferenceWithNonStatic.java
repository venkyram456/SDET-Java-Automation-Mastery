package methodreference;

import java.util.Arrays;
import java.util.List;

public class MethodReferenceWithNonStatic {

	public static void main(String[] args) {
		List<String> names = Arrays.asList("venky","gopi","prajwal","naveen");
		MethodReferenceWithNonStatic com = new MethodReferenceWithNonStatic();
		//names.forEach(com::nameS);
		names.sort((s1,s2)->s2.compareTo(s2));
		System.out.println(names);
		
}
	
	public void nameS(String name) {
		System.out.println("Hello "+name+" welcome");
	}
}
