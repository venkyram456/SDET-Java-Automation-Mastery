package stringbufferandstringbuilder;

public class Assignment2 {

	public static void main(String[] args) {
		StringBuilder username = new StringBuilder("user_name");
		username.append("2026");
		username.insert(0, "Admin_");
		System.out.println(username.reverse().toString());
	}

}
