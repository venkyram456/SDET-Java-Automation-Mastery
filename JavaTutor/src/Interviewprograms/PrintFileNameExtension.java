package Interviewprograms;

import java.util.Scanner;

public class PrintFileNameExtension {

	public static void main(String[] args) {
		/*14. Write a java program to print the filename extension in the console
         input (FileName): passport.jpg     output: jpg
         input (FileName): pancard.png      output: png
         input (FileName): resume.pdf       output: pdf*/  
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter file name");
		String fileName = sc.nextLine();
		int dot = fileName.indexOf(".");
		System.out.println(fileName.substring(dot+1));
		sc.close();
	}

}
