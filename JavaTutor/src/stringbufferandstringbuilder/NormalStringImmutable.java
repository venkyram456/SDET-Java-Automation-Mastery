package stringbufferandstringbuilder;

public class NormalStringImmutable {

	public static void main(String[] keys) {
	    String n1 = "venky";
	    String n2 = "venky";
	    
	    System.out.println(n1==n2);
	    n1 = n1+"Batman";
	    System.out.println(n1==n2);
	    
	    String n3 = "venkyBatman";
	    
	    System.out.println(n1==n3);

	}

}
