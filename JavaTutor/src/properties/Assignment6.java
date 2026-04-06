package properties;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class Assignment6 {
	

	public static void main(String[] args) throws IOException {
		
		File file = new File("./ghost.properties");
		
		
		
	
		
		try {
			Properties prop = new Properties();
			FileInputStream fis = new FileInputStream(file);
					prop.load(fis);
			
			}
		catch(FileNotFoundException e) {
			System.out.println("Error: The config file is missing! Please check the file path. "+e.getMessage());
		}

	}
	
	

}
