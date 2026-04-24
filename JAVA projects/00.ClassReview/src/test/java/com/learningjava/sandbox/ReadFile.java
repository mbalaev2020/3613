package com.learningjava.sandbox;

import java.io.File;  
import java.io.FileNotFoundException;  
import java.util.Scanner;  
import java.util.function.Consumer;  

public class ReadFile {  

    public static void process(final String fileName) {  
        process(fileName, System.out::println, 1);  
    }  

    public static void process(final String fileName, Consumer<String> consumer) {  
        process(fileName, consumer, 1);  
    }  

    public static void process(final String fileName, Consumer<String> consumer, int skip) {  
        try {  
            File myObj = new File(fileName);  
            Scanner myReader = new Scanner(myObj);  
            int rowCount = 0;  

            while (myReader.hasNextLine()) {  
                if (rowCount < skip) {  
                    myReader.nextLine();  
                    rowCount++;  
                    continue;  
                }  

                String data = myReader.nextLine();  
                consumer.accept(data);  
            }  
            myReader.close();  

        } catch (FileNotFoundException e) {  
            System.out.println("An error occurred.");  
            e.printStackTrace();  
        }  
    }  
}
