package strings;

public class StringEqualsIgnoreCaseMethod {

	public static void main(String[] args) {
		
		//equals ignore case is use to check the text is same but have different letters with upper and lower
		
		String text = "veNky iS in Home";
		String text1  = "venky is in home";
		String text2 = "VENKY IS IN HOME AND";
		
		System.out.println(text.equalsIgnoreCase(text1));
	    System.out.println(text1.equalsIgnoreCase(text2));
	    System.out.println(text.equalsIgnoreCase(text2));

	}

}
