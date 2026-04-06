package properties;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

public class Assignment4 {

	public static void main(String[] args) throws IOException {
		File file = new File("./Config.properties");
		
		Properties prop = new Properties();
		FileInputStream fis = new FileInputStream(file);
		prop.load(fis);
		prop.remove("Status");
		FileOutputStream fi = new FileOutputStream(file);
		prop.store(fi, "Status deleted");
		
		System.out.println(prop);
	}

}
