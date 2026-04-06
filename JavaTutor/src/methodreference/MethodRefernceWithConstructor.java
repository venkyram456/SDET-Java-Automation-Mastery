package methodreference;

import java.util.*;

public class MethodRefernceWithConstructor {

	public static void main(String[] args) {
		List<String> name = Arrays.asList("java","python","c++");
		name.forEach(constr::new);
		

	}

}

class constr{
	String name;
	
	
	public constr(String name) {
		this.name = name;
		System.out.println(name);
	}
}
