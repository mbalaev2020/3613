package com.learningjava;

import java.util.Map;
import java.util.function.Consumer;
import java.util.HashMap;
import java.util.List;
import java.util.ArrayList;

import com.learningjava.dto.User;
import com.learningjava.leraningjava.dto.TopStock;
import com.learningjava.utility.ReadFileUtility;

public class QueryOptions { 
    private static final String directory = System.getenv("CST_3613_STOCK_DATA");

    public static final Map<String, Consumer<String>> map = new HashMap<>(); 

    static {
        map.put("-users", QueryOptions::users);
        map.put("-topstocks", QueryOptions::topStocks);
        map.put("-aboutme", QueryOptions::aboutMe);
    }

    
   

    
    private static void topStocks(String query) {
        String fileName = "/Top Rated Stocks 2025-02-01.csv";
        List<TopStock> list = new ArrayList<>();
        ReadFileUtility.process(directory + fileName, list::add, 1, TopStock::populate);
        list.forEach(System.out::println);
    }

    
    private static void users(String query) {
        String fileName = "/user-data.csv";
 List<User> list = new ArrayList<>();
     ReadFileUtility.process(directory + fileName, list::add, 1, User::populate);
        list.forEach(System.out::println);
    }

    
    private static void aboutMe(String query) {
        System.out.println("Makhmud Balaev, loves Java, JavaScript, HTML, and FXML");
    }
}
