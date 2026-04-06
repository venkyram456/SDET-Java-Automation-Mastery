package properties;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;
import java.util.Scanner;

public class Assignment5 {

	public static void main(String[] args) throws IOException {
		File file = new File("./Config.properties");
		if(!file.exists()) {
			file.createNewFile();
		}
		Properties prop = new Properties();
		FileInputStream fis = new FileInputStream(file);
		prop.load(fis);
		prop.setProperty("browser", "chrome");
		prop.setProperty("timeout", "10");
		
		System.out.println("Enter your username:");
		Scanner sc = new Scanner(System.in);
		String user = sc.nextLine();
		prop.setProperty("username", user);
		
		FileOutputStream fi = new FileOutputStream(file);
		prop.store(fi, "New");
		
		System.out.println("Automation will now start on "+prop.getProperty("browser")+" for user "+prop.getProperty("username")+" with a timeout of "+prop.getProperty("timeout")+" seconds.");
		

	}

}
