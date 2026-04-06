package files;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class FileOperations2 {

	public static void main(String[] args) throws FileNotFoundException {
		File file = new File("./test.txt");
		FileInputStream fis = new FileInputStream(file);
		Scanner sc = new Scanner(new FileInputStream(file));
		String text= "";
		while(sc.hasNext()) {
			text += sc.nextLine() + "\n";
			System.out.println(sc.nextLine());
		}
		System.out.println(text);
	}

}
