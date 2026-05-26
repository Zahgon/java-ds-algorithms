package com.anthonynsimon.algorithms.strings;

public final class Reverser {

    public static String reverse(String str) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static void swap(char[] charArray, int a, int b) {
        char temp = charArray[a];
        charArray[a] = charArray[b];
        charArray[b] = temp;
    }
}
