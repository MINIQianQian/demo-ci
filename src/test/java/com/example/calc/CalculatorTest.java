package com.example.calc;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {

    @Test
    void add_shouldWork() {
        Calculator c = new Calculator();
        assertEquals(7, c.add(3, 4));
    }

    @Test
    void div_shouldThrowWhenDivideByZero() {
        Calculator c = new Calculator();
        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> c.div(10, 0)
        );
        assertEquals("b must not be 0", ex.getMessage());
    }
}
