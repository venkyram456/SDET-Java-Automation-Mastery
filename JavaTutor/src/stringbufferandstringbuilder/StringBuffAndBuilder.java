package stringbufferandstringbuilder;

public class StringBuffAndBuilder {

	public static void main(String[] args) {
		StringBuffer sb1 = new StringBuffer("venky");
		StringBuffer sb2 = new StringBuffer("venky");
		
		
		sb1.append("Batman");
		
		
		StringBuffer sb3 = new StringBuffer("venkyBatman");
		
		
		
		System.out.println(sb1==sb3);
		
		//System.out.println(sb1.compareTo(sb2));
	}

}
