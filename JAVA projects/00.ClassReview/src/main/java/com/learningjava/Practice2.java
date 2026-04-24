package com.learningjava;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class Practice2 extends Practice1 {

    static boolean boobooh(Integer yyy) {
        return yyy % 3 == 0;
    }

    static boolean isGreaterThan50(Integer input) {
        return input > 50;
    }

    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>();
        for (int i = 1; i <= 101; i++) {
            list.add(i);
        }

        Predicate<Integer> evenNumbers = e -> e % 2 == 0;

        List<Integer> filterList = list.stream()
                .filter(Practice2::isGreaterThan50)
                .filter(evenNumbers)
                .filter(e -> e % 30 == 0)
                .collect(Collectors.toList());

        System.out.println("filterList: " + filterList);

        List<Integer> numbers = new ArrayList<>();
        numbers.add(3);
        numbers.add(13);
        numbers.add(103);

        float total = 0, average;
        for (Integer current : numbers) {
            total += current;
        }

        average = total / numbers.size();

        System.out.println("total=" + total);
        System.out.println("average=" + average);

        e1();
    }

    public static void e1() {
        List<Object> data = new ArrayList<>();

        data.add("Apple");
        data.add("Microsoft");
        data.add(45);
        data.add(100);
        data.add(3.0f);

        float total = 0;
        for (Object currentRow : data) {
            if (currentRow instanceof Float) {
                total += (float) currentRow;
            } else if (currentRow instanceof Integer) {
                total += (int) currentRow;
            }
        }

        System.out.println("total=" + total);
    }
}
