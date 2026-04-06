package properties;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;
import java.util.Set;

public class Assignment3 {

	public static void main(String[] args) throws IOException {
		File file = new File("./Config.properties");
		Properties prop = new Properties();
		FileInputStream fis = new FileInputStream(file);
		prop.load(fis);
		
		
		
      String key = prop.getProperty("environment");
      
      if(key.equals("QA")) {
    	  System.out.println("Connecting to QA Server: http://qa.myapp.com");
      }
      else if(key.equals("Prod")) {
    	  System.out.println("Connecting to Production: http://myapp.com");
      }
      else {
    	  System.out.println("Invalid Environment!");
      }
			
			
		
		
		
	}

}
