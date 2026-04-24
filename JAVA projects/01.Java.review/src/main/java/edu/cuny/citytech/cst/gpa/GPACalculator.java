package edu.cuny.citytech.cst.gpa;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class GPACalculator {

    public static class Score {
        private final float range1;
        private final float range2;
        private final String letterGrade;
        private final float gpa;

        public Score(float range1, float range2, String letterGrade, float gpa) {
            this.range1 = range1;
            this.range2 = range2;
            this.letterGrade = letterGrade;
            this.gpa = gpa;
        }

        public String getLetterGrade() {
            return letterGrade;
        }

        public float getGpa() {
            return gpa;
        }

        public float getRange1() {
            return range1;
        }

        public float getRange2() {
            return range2;
        }
    }

    private static List<Score> scoreTable = Arrays.asList(
        new Score(0f, 59.9f, "F", 0.0f),
        new Score(60f, 74.9f, "D", 1.0f),
        new Score(75f, 76.9f, "C", 2.0f),
        new Score(77f, 79.9f, "C+", 2.3f),
        new Score(80f, 82.9f, "B-", 2.7f),
        new Score(83f, 86.9f, "B", 3.0f),
        new Score(87f, 89.9f, "B+", 3.3f),
        new Score(90f, 92.9f, "A-", 3.7f),
        new Score(93f, 100f, "A", 4.0f),
        new Score(100.1f, 104f, "A+", 4.3f)
    );

    public static Score calculateGrade(float score) {
        Optional<Score> result = scoreTable.stream()
            .filter(e -> e.getRange1() <= score && e.getRange2() >= score)
            .findFirst();
        
        return result.orElse(new Score(0, 0, "?", 0.0f));
    }

    public static float getGPA(String letterGrade) {
        Optional<Score> result = scoreTable.stream()
            .filter(e -> e.getLetterGrade().trim().equalsIgnoreCase(letterGrade))
            .findFirst();
        
        return result.map(Score::getGpa).orElse(0.0f);
    }
}
