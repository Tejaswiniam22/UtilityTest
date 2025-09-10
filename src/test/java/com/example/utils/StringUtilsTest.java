package com.example.utils;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

public class StringUtilsTest {

    private StringUtils utils;

    @BeforeEach
    public void setUp() {
        utils = new StringUtils();
    }

    @ParameterizedTest(name = "\"{0}\" -> {1}")
    @CsvSource({
            "madam, true",
            "racecar, true",
            "MadAm, true",
            "'nurses run', true",
            "hello, false",
            "'', false",
            "' ', false"
    })
   public boolean isPalindrome(String input) {
    if (input == null) return false;
    String clean = input.replaceAll("\\s+", "").toLowerCase();
    return clean.equals(new StringBuilder(clean).reverse().toString());
}


    @Test
    public void testReverse() {
        assertEquals("cba", utils.reverse("abc"));
        assertEquals("", utils.reverse(""));
        assertEquals("a", utils.reverse("a"));
    }

    @Test
    public void testIsBlank() {
        assertTrue(utils.isBlank(null));
        assertTrue(utils.isBlank("   "));
        assertFalse(utils.isBlank("abc"));
    }
}
