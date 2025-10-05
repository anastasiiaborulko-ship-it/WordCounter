package com.example.wordcounter;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class MetricsCalculator {

    public enum Metric { SENTENCES, WORDS, CHARS, NUMBERS }

    private MetricsCalculator() { }

    public static int count(Metric metric, String text) {
        if (text == null || text.isEmpty()) return 0;
        switch (metric) {
            case SENTENCES:
                return countSentencesRegex(text);
            case WORDS:
                return countWordsNoRegex(text);
            case CHARS:
                return countCharsNoRegex(text);
            case NUMBERS:
                return countNumbersRegex(text);
            default:
                return 0;
        }
    }

    private static int countSentencesRegex(String text) {
        String[] parts = text.trim().split("[.!?]+");
        int count = 0;
        for (String p : parts) {
            if (!p.trim().isEmpty()) count++;
        }
        return count;
    }

    private static int countNumbersRegex(String text) {
        Pattern pattern = Pattern.compile("(?<!\\w)[+-]?\\d+(?:[.,]\\d+)?(?!\\w)");
        Matcher matcher = pattern.matcher(text);
        int count = 0;
        while (matcher.find()) {
            count++;
        }
        return count;
    }

    private static int countWordsNoRegex(String text) {
        int count = 0;
        boolean inToken = false;
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            boolean isSeparator = Character.isWhitespace(c) || c == ',' || c == '.';
            if (isSeparator) {
                if (inToken) {
                    count++;
                    inToken = false;
                }
            } else {
                inToken = true;
            }
        }
        if (inToken) count++;
        return count;
    }

    private static int countCharsNoRegex(String text) {
        int count = 0;
        for (int i = 0; i < text.length(); i++) {
            if (!Character.isWhitespace(text.charAt(i))) {
                count++;
            }
        }
        return count;
    }
}
