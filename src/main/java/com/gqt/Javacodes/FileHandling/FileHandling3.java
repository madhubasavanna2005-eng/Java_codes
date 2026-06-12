package com.gqt.Javacodes.FileHandling;

import java.io.*;

public class FileHandling3 {

	public static void main(String[] args) throws IOException {
		
		
				String p1 = " D:\\input2.txt ";
				String p2 = " D:\\output2.txt";
				FileReader fr = new FileReader(p1);
				BufferedReader br = new BufferedReader(fr);
				int temp;
				FileWriter fw = new FileWriter(p2);
				BufferedWriter bw = new BufferedWriter(fw);
				while((temp=br.read())!=-1) {
					bw.write(temp);
				}
				bw.close();
				br.close();
				fw.close();
				fr.close();
				

				


			

	

}
}
