package com.coforge.Day07_07_26Prj;

import java.io.Closeable;
import java.io.IOException;

public class printer implements Closeable{
	
	public static void usePrinter() {
		System.out.println("Printer is ready to use");
	}

	@Override
	public void close() throws IOException {
		System.out.println("Printer is Closed by TRY");
		
	}

}
