package testjava;

import java.io.File;
import java.io.IOException;

public class FolderCreation {

	public static void main(String[] args) throws IOException {
		File folder=new File("E:\\javaworkspace\\SeleniumSeasons\\abcfolder");
        System.out.println(folder.mkdir());
	    System.out.println("end of program");
	}
}
