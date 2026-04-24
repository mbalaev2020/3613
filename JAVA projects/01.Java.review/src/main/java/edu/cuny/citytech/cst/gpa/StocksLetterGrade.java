package edu.cuny.citytech.cst.gpa;

import java.util.HashMap;
import java.util.Map;

public class StocksLetterGrade {
    static Map<String, Float> gradeMap = new HashMap<>();

    static {
        gradeMap.put("A+", 4.3f);
        gradeMap.put("A", 4.0f);
        gradeMap.put("A-", 3.7f);
        gradeMap.put("B+", 3.3f);
        gradeMap.put("B", 3.0f);
        gradeMap.put("B-", 2.7f);
        gradeMap.put("C+", 2.3f);
        gradeMap.put("C", 2.0f);
        gradeMap.put("C-", 1.7f);
        gradeMap.put("D+", 1.3f);
        gradeMap.put("D", 1.0f);
        gradeMap.put("D-", 0.7f);
        gradeMap.put("F", 0.0f);
    }

    public static float getGPA(String letterGrade) {
        return gradeMap.getOrDefault(letterGrade, 0.0f);
    }

    public static void main(String[] args) {
        System.out.println("GPA for A+: " + getGPA("A+"));
        System.out.println("GPA for C: " + getGPA("C"));
        System.out.println("GPA for invalid grade X: " + getGPA("X"));
    }
}
