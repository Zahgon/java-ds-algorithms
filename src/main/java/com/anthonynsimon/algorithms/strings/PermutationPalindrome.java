package com.anthonynsimon.algorithms.strings;

public final class PermutationPalindrome {

    public static boolean isPermutationOfPalindrome(String str) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static String cleanUp(String str) {
        Sanitizer sanitizer = new Sanitizer();
        char[] blacklist = { ',', '-', '!', '.', ' ', ';', '\'', ':', '"', '?' };
        String sanitizedStr = sanitizer.sanitize(str, blacklist);
        return sanitizedStr.toLowerCase();
    }
}
