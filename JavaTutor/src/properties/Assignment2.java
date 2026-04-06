package properties;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

public class Assignment2 {

	public static void main(String[] args) throws IOException {
		File file = new File("./Config.properties");
		
		Properties prop = new Properties();
		FileInputStream ff = new FileInputStream(file);
		prop.load(ff);
		prop.setProperty("Status", "Passed");
		FileOutputStream fis = new FileOutputStream(file);
		prop.store(fis, "New Status property added");
		
		
		
		
		System.out.println(prop);
		
	}

}
