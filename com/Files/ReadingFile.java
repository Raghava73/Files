package com.Files;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class ReadingFile {
    public static void main(String[] args) {
        File myObj = new File("filename.txt");
 
        try (FileReader fr = new FileReader(myObj)) {
            int ch;
            while ((ch = fr.read()) != -1) {  
            	System.out.print((char) ch);
            }

        } catch (IOException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
        }
    }
}
