package com.aritra.junitbasic;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class Exercise3AssertionsTest {
    @Test
    void shouldUseDifferentJUnitAssertions() {
        Object value = new Object();
        Object nullValue = null;

        assertAll(
                () -> assertEquals(5, 2 + 3),
                () -> assertTrue(5 > 3),
                () -> assertFalse(5 < 3),
                () -> assertNull(nullValue),
                () -> assertNotNull(value)
        );
    }
}
