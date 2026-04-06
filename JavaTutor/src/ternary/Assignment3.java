package ternary;

public class Assignment3 {

	public static void main(String[] args) {
		
		boolean isLoggedIn = true;
		boolean isAdmin = false;
		String accessMessage = (isLoggedIn && isAdmin) ? "Welcome, Boss!" : (isLoggedIn) ? "Welcome, User!" : "Please log in";
		System.out.println(accessMessage);
	}

}
