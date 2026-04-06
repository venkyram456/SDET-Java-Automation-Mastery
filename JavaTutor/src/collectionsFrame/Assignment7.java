package collectionsFrame;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class Assignment7 {

	public static void main(String[] args) {
		
		Map<String,Long> ph = new HashMap<>();
		
		ph.put("venky", 9848022337L);
		ph.put("vinay", 9734562303L);
		ph.put("vikram", 9603478593L);
		ph.put("vinodh", 8873456903L);
		ph.put("praveen", 7676554768L);
		
		System.out.println(ph.containsKey("vikram"));
		
		
		Set<String> map = ph.keySet();
		for (String keys : map) {
			if(keys.equals("venky")) {
				System.out.println("Name : "+keys+" and his phone number is : "+ph.get(keys));
			}
			
		}
		
		if(ph.containsKey("vijay")) {
			System.out.println(ph.get("vijay"));
		}
		else {
			System.out.println("Contact not found");
		}
		
		
	}

}
