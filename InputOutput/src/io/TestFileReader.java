package io;

import java.io.FileNotFoundException;
import java.io.FileReader;

public class TestFileReader {

	public static void main(String[] args) throws Exception {
		
		FileReader file = new FileReader("C:/Users/KV393/Desktop/New folder/hello.txt");
		
		int i = file.read();
		
		while (i != -1) {
			
			System.out.print((char)i);
			i = file.read();
			
		}
		file.close();
		
	}
	
}
