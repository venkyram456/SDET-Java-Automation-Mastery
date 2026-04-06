package files;

import java.io.File;
import java.io.IOException;
import java.util.Arrays;

public class FileOperations1 {

	public static void main(String[] args) throws IOException {

            File f = new File("/.venky");
            //to create file
            System.out.println(f.createNewFile());
            //to create folder
          System.out.println(f.mkdir());
            //to check file exists
            System.out.println(f.exists());
            //to delete the file
            System.out.println(f.delete());
            //to check it is only readlable
            System.out.println(f.canWrite());
            //to make it read to write
            System.out.println(f.setWritable(true));
           System.out.println(f.canWrite());
            //to create file inside the project
            System.out.println(f.createNewFile());
            //to make folder inside the project
            System.out.println(f.mkdir());
            //to make multiple folder inside folders
            System.out.println(f.mkdirs());
            //to get folder names in the folder or file names inside the folder
            System.out.println(Arrays.toString(f.list()));
            //to check each file path
           System.out.println(Arrays.toString(f.listFiles()));
            //to get the folder or file name
            System.out.println(f.getName());
            //to get the parent of the folder
            System.out.println(f.getParent());
            //to get full path
            System.out.println(f.getAbsolutePath());
           
            
            
            
            
	}

}
