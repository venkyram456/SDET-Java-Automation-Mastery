package stringbufferandstringbuilder;

public class Assignment3 {

	public static void main(String[] args) {
		StringBuilder sb1 = new StringBuilder("Java"); 
		StringBuilder sb2 = new StringBuilder("Java");
		
		String s1 = sb1.toString();
		String s2 = sb2.toString();
		System.out.println(s1.equals(s2));
	}

}
