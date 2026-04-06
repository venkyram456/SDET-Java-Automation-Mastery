package files;

import java.io.File;
import java.io.IOException;
import java.io.PrintStream;

public class SetOut {

	public static void main(String[] args) throws IOException {
		File file = new File("./writing.txt");
		
		PrintStream print = new PrintStream(file);
		
		System.setOut(print);
		
		System.out.println("\nsecond line");

	}

}
