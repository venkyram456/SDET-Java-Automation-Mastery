package strings;

public class StringReplaceAndReplaceAllMethod {

	public static void main(String[] args) {
		
		//this method will replace full text or single lettelr of any single word
		
		String rep = "WE are not replacing anything her";
		
		System.out.println(rep.replace("not", ""));
		System.out.println(rep.replace("not", "goint to"));
		System.out.println(rep.replace("n", "N"));
		System.out.println(rep.replaceAll("WE are not replacing anything her", "replaced all"));
	}

}
