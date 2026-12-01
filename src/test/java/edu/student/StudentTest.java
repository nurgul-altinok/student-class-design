package edu.student;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StudentTest {
    @Test
    void validStudentStoresAndNormalizesInput() {
        Student student = new Student(" S1001 ", " Ada Yılmaz ", " ada@example.edu ");

        assertAll(
                () -> assertEquals("S1001", student.getStudentId()),
                () -> assertEquals("Ada Yılmaz", student.getName()),
                () -> assertEquals("ada@example.edu", student.getEmail())
        );
    }
}
