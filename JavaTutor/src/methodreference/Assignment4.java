package methodreference;

import java.util.Arrays;
import java.util.List;

public class Assignment4 {

	public static void main(String[] args) {
		List<String> name = Arrays.asList("java","python","c++");
		name.replaceAll(s->s.toUpperCase());
		System.out.println(name);

	}

}
