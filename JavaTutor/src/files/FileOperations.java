package files;

import java.io.File;
import java.io.IOException;
import java.sql.Date;
import java.util.Arrays;

public class FileOperations {

	public static void main(String[] args) throws IOException {
		
		File f = new File("C:\\Users\\jaish\\OneDrive\\Documents\\abc");
//	File f1 = new File(f.getParent()+"/resume.docx");
//	System.out.println(f1.createNewFile());
		System.out.println(f.isDirectory());
		//System.out.println(f.mkdirs());
		//System.out.println(f.list());
//		String arr = Arrays.toString(f.listFiles());
//		System.out.println(arr+"\n");
//		for(String Names : arr) {
//			System.out.print(Names + " ");
//		}
		
		//System.out.println(f.mkdir());
		//f.delete();
		//System.out.println(f.exists());
		//System.out.println(f.exists());
//		if(f.exists()) {
//			f.delete();
//			System.out.println(f.exists());
//		}
//		System.out.println(f.canWrite());
//		System.out.println(f.setWritable(true));
//		System.out.println(f.canWrite());
		
		//System.out.println(f.delete());
		//System.out.println(f.isHidden());
	}

}
