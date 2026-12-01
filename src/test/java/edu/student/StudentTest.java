package edu.student;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StudentTest {
    @Test
    void validStudentStoresAndNormalizesInput() {
        Student student = new Student(" S1001 ", " Nurgül Altınok ", " nurgul.altinok@example.edu ");

        assertAll(
                () -> assertEquals("S1001", student.getStudentId()),
                () -> assertEquals("Nurgül Altınok", student.getName()),
                () -> assertEquals("nurgul.altinok@example.edu", student.getEmail())
        );
    }
}
