package IiteratoriistIteratorandenumeration;

import java.util.Arrays;
import java.util.Enumeration;
import java.util.Vector;

public class Assignment3 {
	
	public static void main(String[] args) {
		
		Vector<String> list = new Vector<>(Arrays.asList("PROD_01", "PROD_02", "PROD_03"));
		
		
		
		Enumeration<String> en = list.elements();
		while(en.hasMoreElements()) {
			System.out.println(en.nextElement());
		}
		
		
		
	}

}
