package properties;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Collection;
import java.util.Map.Entry;
import java.util.Properties;
import java.util.Set;

public class PropertiesCreation {

	public static void main(String[] args) throws IOException {
		
		File file = new File("./user.properties");
		file.createNewFile();
		
		Properties pp = new Properties();
		pp.setProperty("UserName", "Venky");
		pp.setProperty("Password", "Venky7676@");
		pp.setProperty("URL", "www.venky.com");
		pp.setProperty("location", "Bangalore");
		
		FileOutputStream fis = new FileOutputStream(file);
		pp.store(fis, "New Data");
		
		FileInputStream ff = new FileInputStream(file);
		pp.load(ff);
		
		Set<String> keys = pp.stringPropertyNames();
		System.out.println(keys);
		
		Collection<Object> values = pp.values();
		System.out.println(values);
		
		Set<Entry<Object,Object>> entry = pp.entrySet();
		for (Entry<Object, Object> entry2 : entry) {
			Object ke = entry2.getKey();
			Object va = entry2.getValue();
			System.out.println(ke+" = "+va);
		}
		
		System.out.println(pp.getProperty("UserName"));

	}

}
