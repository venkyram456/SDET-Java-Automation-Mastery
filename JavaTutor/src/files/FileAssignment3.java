package files;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileReader;
import java.util.Scanner;

public class FileAssignment3 {

	public static void main(String[] args) {
		File file = new File("./test.txt");
		try(FileReader fis = new FileReader(file);
				Scanner sc = new Scanner(new FileInputStream(file));
				BufferedReader br = new BufferedReader(fis);) {
			int data;
			String text = "";
			int vowelsCount = 0;
			while((data = fis.read())!=-1) {
				text = String.valueOf((char)data);
				if(text.equalsIgnoreCase("a")||text.equalsIgnoreCase("e")||text.equalsIgnoreCase("i")||text.equalsIgnoreCase("o")||text.equalsIgnoreCase("u")) {
					vowelsCount++;
				}
				
				
			}
			System.out.print(vowelsCount);
		}
		catch(Exception e) {
			System.out.println("Error is "+e.getMessage());
		}
	}

}
