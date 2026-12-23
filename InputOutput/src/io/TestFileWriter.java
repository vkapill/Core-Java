package io;

import java.io.FileWriter;
import java.io.IOException;

public class TestFileWriter {

	public static void main(String[] args) throws IOException {
		
		FileWriter file = new FileWriter("C:/Users/KV393/Desktop/New folder/hello.txt");
		
		file.write("java is a oop lang");
		
		System.out.println("Text Sussesfully write");
		file.close();
		
	}
	
}
