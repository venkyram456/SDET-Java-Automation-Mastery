package strings;

public class StringIsEmptyAndIsBlankMethod {

	public static void main(String[] args) {
		
		String s = "    ";
		String s1 = "";
		String s2 = "venky";
		
		System.out.println(s.isEmpty());// it is not empty because we have spaces even that will consider as index 
		System.out.println(s.length());//see here length is 4 so it is not empty
		System.out.println(s1.isEmpty());//s1 is empty
		System.out.println(s.isBlank());// see here s as spaces but no value so it is blank
		System.out.println(s2.isBlank());// see here value is present so it is false
	}

}
