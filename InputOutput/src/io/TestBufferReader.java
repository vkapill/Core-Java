package io;

import java.io.BufferedReader;
import java.io.FileReader;

public class TestBufferReader {

	public static void main(String[] args) throws Exception {
		
		BufferedReader rb = new BufferedReader(new FileReader("C:/Users/KV393/Desktop/New folder/hello.txt"));
		
		String line  = rb.readLine();
		
		while(line != null) {
			System.out.println(line);
			line=rb.readLine();
		}
		rb.close();
		
	}
	
}
