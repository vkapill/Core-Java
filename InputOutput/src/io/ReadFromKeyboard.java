package io;

import java.io.BufferedReader;
import java.io.FileWriter;
import java.io.InputStreamReader;
import java.io.PrintWriter;

public class ReadFromKeyboard {

	public static void main(String[] args) throws Exception {
		
		PrintWriter file = new PrintWriter(new FileWriter("C://Users//KV393//Desktop//New folder//hello.txt"));
		
		System.out.println("start writing your text here...");
		
		InputStreamReader kb = new InputStreamReader(System.in);
		
		BufferedReader in = new BufferedReader(kb);
		
		String line = in.readLine();
		
		while(!line.equals("exit")) {
			
			file.println(line);
			line = in.readLine();
			
		}
		

		in.close();
		file.close(); 
		kb.close();
	}
	
}
