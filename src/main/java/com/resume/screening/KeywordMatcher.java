package com.resume.screening;

import java.util.*;

public class KeywordMatcher {
    public static Map<String, Integer> matchKeywords(String text, List<String> keywords) {
        Map<String, Integer> matches = new HashMap<>();
        String lowerText = text.toLowerCase();
        
        for (String keyword : keywords) {
            int count = (lowerText.split(keyword.toLowerCase()).length) - 1;
            if (count > 0) {
                matches.put(keyword, count);
            }
        }
        return matches;
    }
}
