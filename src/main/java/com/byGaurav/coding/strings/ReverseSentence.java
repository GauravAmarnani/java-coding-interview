package com.byGaurav.coding.strings;

import static java.lang.System.*;

public final class ReverseSentence {

    private ReverseSentence() {}

    public static void main(String...args) {

        out.println("Expected =awesomeisJava====\nResult   =" + ReverseSentence.reverseWithoutWhitespaces("Java is awesome") + "====");
        out.println("\nExpected =JavafromworldHello====\nResult   =" + ReverseSentence.reverseWithoutWhitespaces("   Hello    world   from   Java   ") + "====");
        out.println("\nExpected =Ready?world!Hello,====\nResult   =" + ReverseSentence.reverseWithoutWhitespaces("Hello, world! Ready?") + "====");
        out.println("\nExpected =solo====\nResult   =" + ReverseSentence.reverseWithoutWhitespaces("   solo    ") + "====");
        out.println("\nExpected =awesome is Java====\nResult   =" + ReverseSentence.reverseWithWhitespaces("Java is awesome") + "====");
        out.println("\nExpected =   Java   from   world    Hello   ====\nResult   =" + ReverseSentence.reverseWithWhitespaces("   Hello    world   from   Java   ") + "====");
        out.println("\nExpected =Ready? world! Hello,====\nResult   =" + ReverseSentence.reverseWithWhitespaces("Hello, world! Ready?") + "====");
        out.println("\nExpected =    solo   ====\nResult   =" + ReverseSentence.reverseWithWhitespaces("   solo    ") + "====");
    }

    public static String reverseWithoutWhitespaces(String input) {

        if(input == null)
            throw new IllegalArgumentException("Input value cannot be null.");

        StringBuilder reversed = new StringBuilder(input.length());

        int current = input.length() - 1;

        while(current >= 0) {

            //skip spaces
            while(current >= 0 && Character.isSpaceChar(input.charAt(current)))
                current--;

            if (current < 0)
                break; // nothing left but spaces

            int end = current;
            while(current >= 0 && !(Character.isSpaceChar(input.charAt(current))))
                current--;
            int start = current + 1;

            reversed.append(input, start, end + 1);
        }

        return reversed.toString();
    }

    public static String reverseWithWhitespaces(String input) {

        if(input == null)
            throw new IllegalStateException("Input value cannot be null.");

        StringBuilder reversed = new StringBuilder(input.length());

        int current = input.length() - 1;

        while(current >= 0) {

            //spaces
            while(current >= 0 && Character.isSpaceChar(input.charAt(current))) {
                reversed.append(" ");
                current--;
            }

            if (current < 0)
                break; // nothing left but spaces

            int end = current;
            while(current >= 0 && !(Character.isSpaceChar(input.charAt(current))))
                current--;
            int start = current + 1;

            reversed.append(input, start, end + 1);
        }

        return reversed.toString();
    }
}
