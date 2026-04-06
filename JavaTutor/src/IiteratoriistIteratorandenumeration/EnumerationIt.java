package IiteratoriistIteratorandenumeration;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Vector;

public class EnumerationIt {

	public static void main(String[] args) {
		
//		Vector<String> list = new Vector<>(Arrays.asList("venky","pavani","Dharshu","Panu","Jaishankar"));
//		
//		Enumeration<String> enu =       list.elements();
//		
//		while(enu.hasMoreElements()) {
//			//System.out.println(enu.nextElement());
//		}
		
		Hashtable<String,String> hp = new Hashtable<>();
		hp.put("1", "java");
		hp.put("2", "clanguage");
		hp.put("3", "python");
		 

	Enumeration<String> en1 =  hp.elements();
	while(en1.hasMoreElements()) {
		System.out.println(en1.nextElement());
	}
		
	}
	

}
