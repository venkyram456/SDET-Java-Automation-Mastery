package Exception;

import java.io.FileNotFoundException;
import java.util.Scanner;

public class LoginSystem {

	public static void main(String[] args) throws FileNotFoundException {
		Scanner sc= new Scanner(System.in);
		System.out.println("Please enter the password");
		String inputPassword = sc.nextLine();
		String password = "java123";
		
		try {
			if(!inputPassword.equals(password)) {
				throw new InvalidPasswordException("Please enter the correct password");
			}
			System.out.println("Login Successful");
			System.exit(0);
		}
		catch(InvalidPasswordException e) {
			System.out.println(e.getMessage());
		}
		finally {
			System.out.println("Welcome to our website");
		}
		
	}

}
