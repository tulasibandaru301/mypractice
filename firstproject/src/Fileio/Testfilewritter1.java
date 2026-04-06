package Fileio;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class Testfilewritter1 {

	public static void main(String[] args) throws IOException{
        File f=new File("C:\\Users\\banda\\OneDrive\\Documents\\Tulasi\\sweety.txt");
        f.createNewFile();
      
		System.out.println("there is no exception");
		
	}

}
