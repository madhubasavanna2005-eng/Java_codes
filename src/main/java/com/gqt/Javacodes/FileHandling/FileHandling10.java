package com.gqt.Javacodes.FileHandling;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class FileHandling10 {

	public static void main(String[] args) {
		try {
			String p1 = "D://File1.txt";
			FileWriter fw = new FileWriter(p1);
			fw.write("Hello welcome to GQT");
			fw.close();
			System.out.print("Reading the data from the file:");
			FileReader fr = new FileReader(p1);
			Scanner sc = new Scanner(fr);
			while(sc.hasNextLine()) {
				String temp = sc.next();
				System.out.println(temp);
			}
			sc.close();
			fr.close();
		}
		catch (IOException e) {
			e.printStackTrace();
		}

	}                   

}
