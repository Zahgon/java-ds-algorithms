package com.anthonynsimon.algorithms.strings;

public final class Sanitizer {

    public static String sanitize(String str, char[] blacklist) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static boolean charInArray(char c, char[] charArray) {
        for (char currentChar : charArray) {
            if (currentChar == c) {
                return true;
            }
        }
        return false;
    }
}
