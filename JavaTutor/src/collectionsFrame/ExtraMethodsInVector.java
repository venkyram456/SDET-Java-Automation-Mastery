package collectionsFrame;

import java.util.Vector;

public class ExtraMethodsInVector {

	public static void main(String[] args) {

      Vector v1 = new Vector();
      v1.add("v1");
      v1.add(null);
      v1.add("v2");
      v1.add("v3");
      v1.add("v4");
      v1.add("v5");
      v1.add("v6");
      v1.add("v3");
      
      System.out.println(v1.indexOf("v3"));
      System.out.println(v1.lastIndexOf("v3"));
      System.out.println(v1.isEmpty());
      System.out.println(v1.firstElement());
      System.out.println(v1.lastElement());
      
      

	}

}
