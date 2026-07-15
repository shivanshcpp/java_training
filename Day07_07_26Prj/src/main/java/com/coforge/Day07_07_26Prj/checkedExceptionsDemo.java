package com.coforge.Day07_07_26Prj;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;

public class checkedExceptionsDemo {
	public static void readFile() throws FileNotFoundException{
//		File f =new File("data.txt");
//		Scanner sc=new Scanner(f);
//		System.out.println(sc.nextLine());
//		sc.close();
		try {
			Scanner sc=new Scanner(new File("data.txt"));
			System.out.println(sc.nextLine());
		}
		catch(FileNotFoundException f) {
			f.printStackTrace();
		}
	}
	public static void main(String[] args) throws IOException,FileNotFoundException {
//		File f =new File("data.txt");
//		Scanner sc=new Scanner(f);
//		System.out.println(sc.nextLine());
		readFile();
	}

}
