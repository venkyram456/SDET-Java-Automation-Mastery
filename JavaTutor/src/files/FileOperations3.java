package files;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.IOException;

public class FileOperations3 {

	public static void main(String[] args) throws IOException {
		
	File file = new File("./test.txt");
	
		
		FileReader fir = new FileReader(file);
		int data;
		String text = "";
		while((data = fir.read())!=-1) {
			text += String.valueOf((char)data);
			System.out.print(data);
		}
		System.out.println((char)data);
		
	}
	

	}


