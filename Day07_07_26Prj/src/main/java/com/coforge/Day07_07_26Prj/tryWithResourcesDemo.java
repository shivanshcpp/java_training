package com.coforge.Day07_07_26Prj;

import java.io.IOException;

public class tryWithResourcesDemo {
	public static void main(String [] args) {
		try(printer p=new printer()){
			printer.usePrinter();
		}
		catch(IOException e) {
			e.printStackTrace();
		}
	}
}
