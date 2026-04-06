package methodreference;

import java.util.Arrays;
import java.util.List;

public class Assignment3 {

	public static void main(String[] args) {
		List<Integer> num = Arrays.asList(-10,5,-2,10);
		Assignment3 pr = new Assignment3();
		num.forEach(pr::print);
	}
	
	public  void print(int num) {
		System.out.println(num);
	}

}
