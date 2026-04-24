package edu.cuny.citytech.cst.gpa;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;
import org.junit.jupiter.params.provider.CsvSource;

public class T2_GPA {

    @DisplayName("Calculate GPA using inline CSV data")
    @ParameterizedTest
    @CsvSource({
        "0,F,0.0",
        "2,F,0.0",
        "4,F,0.0",
        "6,F,0.0",
        "8,F,0.0",
        "10,F,0.0",
        "12,F,0.0",
        "14,F,0.0",
        "16,F,0.0",
        "18,F,0.0",
        "20,F,0.0",
        "22,F,0.0",
        "24,F,0.0",
        "26,F,0.0",
        "28,F,0.0",
        "30,F,0.0",
        "32,F,0.0",
        "34,F,0.0",
        "36,F,0.0",
        "38,F,0.0",
        "40,F,0.0",
        "42,F,0.0",
        "44,F,0.0",
        "46,F,0.0",
        "48,F,0.0",
        "50,F,0.0",
        "52,F,0.0",
        "54,F,0.0",
        "56,F,0.0",
        "58,F,0.0",
        "59,F,0.0",
        "60,D,1.0",
        "61.7,D,1.0",
        "64.4,D,1.0",
        "66,D,1.0",
        "67.1,D,1.0",
        "68,D,1.0",
        "69.8,D,1.0",
        "70,D,1.0",
        "72.5,D,1.0",
        "74,D,1.0",
        "75.2,C,2.0",
        "76,C,2.0",
        "77,C,2.0",
        "77.9,C+,2.3",
        "78,C+,2.3",
        "79,C+,2.3",
        "80,B-,2.7",
        "82,B-,2.7",
        "83.3,B,3.0",
        "84,B,3.0",
        "86,B,3.0",
        "88,B,3.0",
        "88.7,B+,3.3",
        "90,B+,3.3",
        "91.3,B+,3.3",
        "91.4,A-,3.7",
        "92,A-,3.7",
        "93,A-,3.7",
        "94.1,A,4.0",
        "96,A,4.0",
        "96.8,A,4.0",
        "98,A,4.0",
        "99.5,A,4.0",
        "100,A,4.0",
        "59,F,0.0",
        "61.7,D,1.0",
        "64.4,D,1.0",
        "67.1,D,1.0",
        "69.8,D,1.0",
        "72.5,D,1.0",
        "75.2,C,2.0",
        "77.9,C+,2.3",
        "80.6,B-,2.7",
        "83.3,B,3.0",
        "86,B,3.0",
        "88.7,B+,3.3",
        "91.4,A-,3.7",
        "94.1,A,4.0",
        "96.8,A,4.0",
        "99.5,A,4.0"
    })
    void testGPA(float score, String letterGrade, float expected) {
        GPA.Score oScore = GPA.calculateGrade(score);
        assertEquals(expected, oScore.gpa());
    }

    @DisplayName("Calculate GPA using CSV file")
    @ParameterizedTest
    @CsvFileSource(resources = "/gpa.csv", numLinesToSkip = 1)
    void testGPAFromCSV(float score, String letterGrade, float expected) {
        GPA.Score oScore = GPA.calculateGrade(score);
        assertEquals(expected, oScore.gpa());
    }
}
