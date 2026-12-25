package io;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.PrintWriter;

public class CheckInvalidEmail {

	public static void main(String[] args) throws Exception {
		
		PrintWriter file = new PrintWriter(new FileWriter("C:/Users/KV393/Desktop/New folder/onlyValidEmails.txt",true));
		
		
		BufferedReader kb = new BufferedReader(new FileReader("C:/Users/KV393/Desktop/New folder/validEmails.txt"));
		
		String line = kb.readLine();
		
		while(line != null) {
			
			if(line.endsWith("@gmail.com")) {
				
			
			file.println(line +" ");
			
			
			}
			line = kb.readLine();
		}
		System.out.println("succesful");
		
		file.close();
		kb.close();
		
	}
	
}
