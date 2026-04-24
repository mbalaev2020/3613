package com.learningjava.repository;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assumptions.assumeTrue;

import java.util.ArrayList;
import java.util.List;
import java.util.Date;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.learningjava.sandbox.ReadFile;

public class T2_ReadFile {

    private String directory;
    private String filePath;

    @BeforeEach
    void setup() {
        directory = System.getenv("CST_3613_STOCK_DATA");
        assumeTrue(directory != null, "CST_3613_STOCK_DATA is not set");
        filePath = directory + "/user-data.csv";
    }

    @Test
    void testProcessFile() {
        System.out.println("Developer: Makhmud Balaev " + new Date());
        ReadFile.process(filePath);
    }

    @Test
    void testFileIsNotEmpty() {
        List<String> list = new ArrayList<>();
        ReadFile.process(filePath, list::add);

        assertFalse(list.isEmpty(), "List should not be empty");
        System.out.println("Total records: " + list.size());
    }

    @Test
    void testFileSizeIsNotEmpty() {
        List<String> list = new ArrayList<>();
        ReadFile.process(filePath, list::add);

        assertFalse(list.isEmpty(), "List should not be empty");
    }
}
