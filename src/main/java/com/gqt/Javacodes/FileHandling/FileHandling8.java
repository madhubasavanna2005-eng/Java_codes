package com.gqt.Javacodes.FileHandling;
import java.io.*;
import java.io.Serializable;
class Cricketer2 implements Serializable{
	String name;
	String country;
	transient int runs;
	transient int wickets;
	int catches;
	

public Cricketer2 (String name,String country,int runs,int wicketes,int catches) {
	super();
	this.name=name;
	this.country=country;
	this.runs=runs;
	this.wickets=wickets;
	this.catches=catches;
}
void display() {
	System.out.print(name);
	System.out.print(country);
	System.out.print(runs);
	System.out.print(wickets);
	System.out.print(catches);
}
}
public class FileHandling8 {

	public static void main(String[] args)throws IOException, ClassNotFoundException {
//Cricketer c1 = new Cricketer("virat","india",13000,500,14000);
//c1.display();
//String p1 = "D://Cricketer.txt";
//FileOutputStream fos = new FileOutputStream(p1);
//ObjectOutputStream oos = new ObjectOutputStream(fos);
//oos.writeObject(c1);

String p1 = "D://Cricketer.txt";
FileInputStream fis = new FileInputStream(p1);
ObjectInputStream ois = new ObjectInputStream(fis);
Cricketer1 c1= (Cricketer1)ois.readObject();
c1.display();


	}

}

