package properties;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

public class Assignment1 {

	public static void main(String[] args) throws IOException {
		File file = new File("./Config.properties");
		file.createNewFile();
		
		Properties prop = new Properties();
		prop.setProperty("browser", "www.amazon.com");
		prop.setProperty("environment", "ecommerce");
		prop.setProperty("timeout", "30sec");
		
		FileInputStream ff = new FileInputStream(file);
		prop.load(ff);
		
		FileOutputStream fis = new FileOutputStream(file);
		prop.store(fis, "System Settings");
		
		System.out.println(prop.getProperty("browser"));
		
		

	}

}
