package files;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Arrays;
import java.util.Scanner;

public class FileAssignment2 {

	public static void main(String[] args) throws FileNotFoundException {
		File file = new File("./test.txt");// alread i have text with data
		Scanner sc = new Scanner(file);
		int data = 0;
		int repeatedWords = 0;
		while(sc.hasNext()) {
		String count = sc.next();
		data++;
		if(count.equalsIgnoreCase("person")) {
			repeatedWords++;
		}
		
		
		}
		System.out.println(data);
		System.out.println(repeatedWords);
		

	}
	

}
