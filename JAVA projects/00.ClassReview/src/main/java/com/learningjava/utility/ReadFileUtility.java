package com.learningjava.utility;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

public class ReadFileUtility {

    public static <T> void process(final String fileName) {
        process(fileName, System.out::println, 1);
    }

    public static <T> void process(final String fileName, Consumer<T> consumer) {
        process(fileName, consumer, 1);
    }

    public static <T> void process(final String fileName, Consumer<T> consumer, int skip) {
//        process(fileName, consumer, skip, e -> e);
    }

    public static <T> void process(final String fileName, Consumer<T> consumer, int skip, Function<String, T> function) {
        process(fileName, consumer, skip, function, e -> true);
    }

    public static <T> void process(final String fileName, Consumer<T> consumer, int skip, 
                                   Function<String, T> function, Predicate<T> predicate) {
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
                T t = function.apply(data);

                if (predicate.test(t)) {
                    consumer.accept(t);
                }
            }

            myReader.close();
        } catch (FileNotFoundException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
        }
    }
}