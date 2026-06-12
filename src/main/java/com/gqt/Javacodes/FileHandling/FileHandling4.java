package com.gqt.Javacodes.FileHandling;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
public class FileHandling4 {

	public static void main(String[] args) throws Exception{
		// TODO Auto-generated method stub
		String p1 = "D:\\input3.txt";
		String p2 = "D:\\output3.txt";
		FileInputStream fis = new FileInputStream(p1);
		BufferedInputStream bis = new BufferedInputStream(fis);
		
		int temp;
		FileOutputStream fos = new FileOutputStream(p2);
		BufferedOutputStream bos = new BufferedOutputStream(fos);
		while((temp=bis.read())!=-1) {
			bos.write(temp);
		}
		bis.close();
		bos.close();
		fis.close();
		fos.close();
		

		

	}

}
