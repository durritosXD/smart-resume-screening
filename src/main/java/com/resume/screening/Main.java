package com.resume.screening;

import java.io.*;
import java.nio.file.*;
import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        // Read job description keywords
        List<String> keywords = Files.readAllLines(Paths.get("job_description.txt"));
        
        // Process resumes
        File[] resumeFiles = new File("resumes").listFiles();
        
        if (resumeFiles != null) {
            List<Map.Entry<String, Integer>> results = Arrays.stream(resumeFiles)
                .map(file -> {
                    try {
                        String text = ResumeParser.parseResume(file.getPath());
                        Map<String, Integer> matches = KeywordMatcher.matchKeywords(text, keywords);
                        int score = matches.values().stream().mapToInt(Integer::intValue).sum();
                        return new AbstractMap.SimpleEntry<>(file.getName(), score);
                    } catch (Exception e) {
                        return new AbstractMap.SimpleEntry<>(file.getName(), 0);
                    }
                })
                .sorted((a, b) -> b.getValue().compareTo(a.getValue()))
                .collect(Collectors.toList());
            
            // Print results
            System.out.println("Ranked Resumes:");
            results.forEach(entry -> 
                System.out.printf("%s: %d points%n", entry.getKey(), entry.getValue()));
        }
    }
}
