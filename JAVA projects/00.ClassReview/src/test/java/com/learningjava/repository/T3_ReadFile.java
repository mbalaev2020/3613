package com.learningjava.repository;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

import org.junit.jupiter.api.Test;
import com.learningjava.utility.ReadFileUtility;
import com.learningjava.leraningjava.dto.TopStock;

import java.util.*;

public class T3_ReadFile {

    private static final String directory = System.getenv("CST_3613_STOCK_DATA");

    private String getDirectory() {
        String directory = System.getenv("CST_3613_STOCK_DATA");
        if (directory == null) {
            directory = "/default/path"; 
        }
        return directory;
    }

    @Test
    void t1() {
        System.out.println("Developer: Makhmud Balaev " + new java.util.Date());
        String directory = getDirectory();
        String filename = "/Top Rated Stocks 2025-02-01.csv";
        ReadFileUtility.process(directory + filename, System.out::println, 1);
    }

    @Test
    void t2() {
        String directory = getDirectory();
        String filename = "/Top Rated Stocks 2025-02-01.csv";
        List<TopStock> list = new ArrayList<>();
        ReadFileUtility.process(directory + filename, list::add, 1, TopStock::populate);

        assertFalse(list.isEmpty(), "Stock list should not be empty after processing.");
        String expected = "WLKP";  
        String actual = TopStockFunction.getMax.apply(list);  
        assertEquals(expected, actual, "Max stock symbol should be WLKP");
    }

    @Test
    void t3() {
        String directory = getDirectory();
        String filename = "/Top Rated Stocks 2025-02-01.csv";
        List<TopStock> list = new ArrayList<>();
        ReadFileUtility.process(directory + filename, list::add, 1, TopStock::populate);

        assertFalse(list.isEmpty(), "Stock list should not be empty after processing.");
        String expected = "AAPL";  
        String actual = TopStockFunction.getMax.apply(list);
        assertEquals(expected, actual, "Min stock symbol should be AAPL");
    }

    @Test
    void t4() {
        String directory = getDirectory();
        String filename = "/Top Rated Stocks 2025-02-01.csv";
        List<TopStock> list = new ArrayList<>();
        ReadFileUtility.process(directory + filename, list::add, 1, TopStock::populate);

        assertFalse(list.isEmpty(), "Stock list should not be empty after processing.");

        
        list.stream().forEach(stock -> {
            System.out.println("Stock Symbol: " + stock.symbol() + ", Dividend Yield: " + stock.divYield());
        });

        
        String expected = "WLKP"; 
        String actual = TopStockFunction.getMax.apply(list);

        assertEquals(expected, actual, "Max stock symbol with expected dividend yield should be WLKP");
    }
}
