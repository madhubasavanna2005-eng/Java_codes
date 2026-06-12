package com.gqt.Javacodes.FileHandling;
import java.io.*;

public class FileHandling2 {

	public static void main(String[] args) throws IOException {
		String p1 = " D://input1.txt ";
		String p2 = " D://output1.txt";
		FileReader fr = new FileReader(p1);
		int temp;
		FileWriter fw = new FileWriter(p2);
		while((temp=fr.read())!=-1) {
			fw.write(temp);
		}
		fw.close();
		fr.close();
		

		


	}

}
