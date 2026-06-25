package com.aritra.junitbasic;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class Exercise1SetupTest {
    @Test
    void shouldSetUpJUnit5AndRunATestSuccessfully() {
        Calculator calculator = new Calculator();

        int result = calculator.add(2, 3);

        assertEquals(5, result);
    }
}
