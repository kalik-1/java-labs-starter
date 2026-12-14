package edu.course.lab07;

import static org.junit.jupiter.api.Assertions.assertNotEquals;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;

class UpperRegisterDelatorTest {
    ArrayList<String> names = new ArrayList<>(List.of("java", "", "git", "maven", "api"));
    UpperRegisterDelator util = new UpperRegisterDelator();

    @Test
    void utilWorks() {
        ArrayList<String> result = util.convertToUpperCase(names);
        System.out.println(result);
    }

    @Test
    void utilCopiesInputList() {
        ArrayList<String> result = util.convertToUpperCase(names);
        assertNotEquals(result, names);
    }
}
