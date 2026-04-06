package stringbufferandstringbuilder;

public class Assignment1 {

	public static void main(String[] args) {
		
		String word = "java";
		word = word + "10000 times";
		
		StringBuilder sb = new StringBuilder("java");
		sb.append("10000 times");

	}

}
