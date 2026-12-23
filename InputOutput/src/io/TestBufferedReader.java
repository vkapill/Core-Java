package io;

import java.io.BufferedWriter;
import java.io.FileWriter;

public class TestBufferedReader {

	public static void main(String[] args) throws Exception {

		BufferedWriter file = new BufferedWriter(new FileWriter("C:/Users/KV393/Desktop/New folder/hello.txt"));

		file.write("public class Hello {");
		file.newLine();
		file.write("  public static void main(String[] args) {");
		file.newLine();
		file.write("   System.out.println(\"hello world\");");
		file.newLine();
		file.write(" }" + "\n" + "}");

		System.out.println("java file write successfully");

		file.close();

	}

}
