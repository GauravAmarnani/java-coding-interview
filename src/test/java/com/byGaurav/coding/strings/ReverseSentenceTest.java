package com.byGaurav.coding.strings;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ReverseSentenceTest {

    @ParameterizedTest
    @CsvSource({"Java is awesome,awesome is Java", "   Hello    world   from   Java  ,Java from world Hello", "Hello, world! Ready?,Ready? world! Hello,", "    solo     ,solo"})
    void reverses(String input, String expected) {
        assertEquals(expected, ReverseSentence.reverseWithoutWhitespaces(input));
        assertEquals(expected, ReverseSentence.reverseWithWhitespaces(input));
    }
}
