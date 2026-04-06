package files;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.Arrays;

public class FileOperations4 {

	public static void main(String[] args) throws IOException {
		
		File file = new File("./test.txt");
		
		FileReader fis = new FileReader(file);
		BufferedReader br = new BufferedReader(fis);
		
		String data;
//		int input;
//		int count = 0;
//		while((data=br.readLine())!=null) {
//			String aa[] = data.split(" ");
//			for(String dd : aa) {
//				char ss[] = dd.toCharArray();
//				for(int i=0;i<ss.length;i++) {
//					count++;
//					//System.out.print(ss[i]);
//					//break;
//				}
//				//break;
//			}
//			
//			//break;
		
		while((data = br.readLine())!=null) {
			System.out.println(data);
			
			}
		//System.out.println(count);
			
		}
	}

	

