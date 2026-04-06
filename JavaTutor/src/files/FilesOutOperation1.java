package files;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

public class FilesOutOperation1 {

	public static void main(String[] args) throws IOException {
		
		File file = new File("./test.txt");
		
			FileInputStream fis = new FileInputStream(file);
			int count;
			int total =0;
			while((count = fis.read()) != -1){
				total++;
				System.out.print((char)count);
			}
			System.out.println(total);
		
		

	}

}
