package com.byGaurav.coding.strings;

public final class ReverseString {

    private ReverseString() {}

    public static String usingReverseMethod(String input) {
        if(input == null)
            throw new IllegalStateException("Input value cannot be null.");
        return new StringBuilder(input).reverse().toString();
    }

    public static String usingForLoop(String input) {
        if(input == null)
            throw new IllegalStateException("Input value cannot be null.");
        StringBuilder stringBuilder = new StringBuilder(input.length());
        for(int i = input.length() - 1; i >= 0; i--)
            stringBuilder.append(input.charAt(i));
        return stringBuilder.toString();
    }

    public static String usingCharArray(String input) {
        if(input == null)
            throw new IllegalStateException("Input value cannot be null.");
        char[] chars = input.toCharArray();
        int left = 0;
        int right = input.length() - 1;
        while(left < right) {
            char temp = chars[left];
            chars[left] = chars[right];
            chars[right] = temp;
            left++;
            right--;
        }
        return new String(chars);
    }

}