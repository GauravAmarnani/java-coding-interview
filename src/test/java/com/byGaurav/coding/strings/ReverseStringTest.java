package com.byGaurav.coding.strings;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ReverseStringTest {

    @ParameterizedTest
    @CsvSource({"hello,olleh", "a,a", "'',''", "ab c,c ba"})
    void reverses(String input, String expected) {
        assertEquals(expected, ReverseString.usingReverseMethod(input));
        assertEquals(expected, ReverseString.usingForLoop(input));
        assertEquals(expected, ReverseString.usingCharArray(input));
    }
}