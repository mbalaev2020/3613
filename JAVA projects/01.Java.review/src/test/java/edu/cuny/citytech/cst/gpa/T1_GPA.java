package edu.cuny.citytech.cst.gpa;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class T1_GPA {

    @Test
    public void t1() {
        GPA.Score score = GPA.calculateGrade(60);
        assertEquals("D-", score.letterGrade());
    }

    @Test
    public void t2() {
        GPA.Score score = GPA.calculateGrade(84);
        assertEquals("B", score.letterGrade());
    }

    @Test
    public void t3() {
        GPA.Score score = GPA.calculateGrade(95);
        assertEquals("A", score.letterGrade());
    }

    @Test
    public void t4() {
        GPA.Score score = GPA.calculateGrade(95);
        assertEquals(4.0f, score.gpa(), 0.01f);  
    }

    @Test
    public void t5() {
        GPA.Score score = GPA.calculateGrade(75);
        assertEquals(2.0f, score.gpa(), 0.01f);
    }

    @Test
    public void t6() {
        GPA.Score score = GPA.calculateGrade(88);
        assertEquals("B+", score.letterGrade());
    }

    @Test
    public void t7() {
        GPA.Score score = GPA.calculateGrade(81);
        assertEquals("B-", score.letterGrade());
    }

    @Test
    public void t8() {
        GPA.Score score = GPA.calculateGrade(98);
        assertEquals("A+", score.letterGrade());
    }

    @Test
    public void t9() {
        GPA.Score score = GPA.calculateGrade(91);
        assertEquals("A-", score.letterGrade());
    }

    @Test
    public void t10() {
        GPA.Score score = GPA.calculateGrade(78);
        assertEquals("C+", score.letterGrade());
    }

    @Test
    public void t11() {
        GPA.Score score = GPA.calculateGrade(71);
        assertEquals("C-", score.letterGrade());
    }
}
