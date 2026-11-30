package FileHandlingProblem;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class FileMain {
 public static void main(String[] args) {
	 File file=new File("file.txt");
	try {
		 FileWriter fw=new FileWriter(file) ;
		 PrintWriter pw=new PrintWriter(fw);
		 pw.write("hello this is file");
		 pw.print(100);
		 pw.flush();
		 pw.close();
		
	}catch(IOException e) {
	
			
	}
	
	try {
		FileReader fr=new FileReader(file);
		BufferedReader bf=new BufferedReader(fr);
		System.out.println(bf.readLine());
		fr.close();
		bf.close();
	}catch (IOException e) {
		
	}
	}
}

