package TestNG;

import java.io.File;
import java.io.FileReader;
//import java.io.FileReader;
import java.io.IOException;

import org.testng.annotations.Test;

public class Filehandling {
	@Test()
	public void file(){
	//File f= new File("src/test/java/Bfile/file2.txt");
	//boolean a= f.mkdir();
		 try (FileReader reader = new FileReader("./Bfile/file2.txt")) {
	            int ch;
	            while ((ch = reader.read()) != -1) {
	                System.out.print((char) ch);
	            }
	        } catch (IOException e) {
	            e.printStackTrace();
	        }
}
}
