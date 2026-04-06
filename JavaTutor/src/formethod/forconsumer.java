package formethod;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.function.BiConsumer;
import java.util.function.Consumer;

public class forconsumer {

	public static void main(String[] args) {
		ArrayList<Integer> wrap = new ArrayList<>();
		
		//wrap.forEach(t->System.out.println(t));
		
		HashMap<Integer,String> map = new HashMap<> ();
		map.put(24, "venky");
		map.put(32, "vikram");
		map.put(56, "vivek");
		
		map.forEach((t,u)->System.out.println(t+""+u));
				
				
			
				
			

	}

}
