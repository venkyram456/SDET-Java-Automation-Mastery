package files;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Arrays;

public class FileAssingment1 {

	public static void main(String[] args) throws IOException {
		
		File file = new File("./test.txt");
		FileInputStream fis = new FileInputStream(file);
		int Data;
		int total = 0;
		int aTotal = 0;
		int nextLineCount = 0;
//		while((Data = fis.read())!=-1) {
//			total++;
//			String aCount = String.valueOf((char)Data);
//			String aa[] = aCount.split(" ");
//			for(String ae : aa) {
//				if(ae.equalsIgnoreCase("a"))
//					aTotal++;
//				}
//			}
//		
//		System.out.println(total);
//		System.out.println(aTotal);

		while((Data = fis.read())!=-1) {
			total++;
			if(Data =='a' || Data=='A') {
				aTotal++;
			}
			if(Data=='\n') {
				nextLineCount++;
			}
		}
		System.out.println(total);
		System.out.println(aTotal);
		System.out.println(nextLineCount);
fis.close();
	}

}
