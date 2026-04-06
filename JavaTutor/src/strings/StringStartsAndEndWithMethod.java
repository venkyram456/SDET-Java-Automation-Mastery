package strings;

public class StringStartsAndEndWithMethod {

	public static void main(String[] args) {
		
		//Starts and ends methos is used to check starting word or ending words and to check a word starts with and ends with
		
		String start = "Hello are you";
		String start1 = "Venkatesh";
		String ends = "where Are you going";
		String ends1 = "Bahuballi";
		
		System.out.println(start.startsWith("Hello"));
		System.out.println(start.startsWith("He"));
		System.out.println(start.startsWith("are"));
		System.out.println(start1.startsWith("Ve"));
		System.out.println(start1.startsWith("Venk"));
		System.out.println(start1.startsWith("Venkatesh"));
		System.out.println(ends.endsWith("going"));
		System.out.println(ends.endsWith("you"));
		System.out.println(ends.endsWith("oing"));
		System.out.println(ends1.endsWith("ahuballi"));
		System.out.println(ends1.endsWith("lli"));
	}

}
