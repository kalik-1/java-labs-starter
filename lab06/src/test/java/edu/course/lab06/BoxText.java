package edu.course.lab06;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;;

class BoxTest {

    @Test
    void testStringBox() {
        Box<String> stringBox = new Box<>("Hello");
        assertEquals("Hello", stringBox.get());

        stringBox.set("World");
        assertEquals("World", stringBox.get());

        /* 
        stringBox.set(67314);
        */
    }

    @Test
    void testIntegerBox() {
        Box<Integer> intBox = new Box<>(14);
        assertEquals(14, intBox.get());

        intBox.set(100);
        assertEquals(100, intBox.get());
    }
}

