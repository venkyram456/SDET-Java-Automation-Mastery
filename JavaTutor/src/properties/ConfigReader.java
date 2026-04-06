package properties;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {

	public static void main(String[] args) throws IOException {
		File file = new File("./Config.properties");
		
		Properties prop = new Properties();
		
		FileInputStream fis = new FileInputStream(file);
		prop.load(fis);
		
		System.out.println(prop.getProperty("browser"));
		
		
	}

}
