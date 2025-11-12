import java.io.*;
import java.nio.file.*;
import java.util.*;

public class Resume {
    private String fileName;
    private String content;
    private int score;
    private List<String> matchedSkills;

    public Resume(String fileName, String content) {
        this.fileName = fileName;
        this.content = content.toLowerCase();
        this.matchedSkills = new ArrayList<>();
        this.score = 0;
    }

    public Resume(String fileName, String content, List<String> requiredSkills) {
        this.fileName = fileName;
        this.content = content.toLowerCase();
        this.matchedSkills = new ArrayList<>();
        this.score = 0;
        calculateScore(requiredSkills);
    }

    public void calculateScore(List<String> requiredSkills) {
        for (String skill : requiredSkills) {
            String skillLower = skill.toLowerCase().trim();
            if (content.contains(skillLower)) {
                matchedSkills.add(skill);
                score += 10; // 10 points per matched skill
            }
        }
    }

    public String getFileName() {
        return fileName;
    }

    public int getScore() {
        return score;
    }

    public List<String> getMatchedSkills() {
        return matchedSkills;
    }

    @Override
    public String toString() {
        return String.format("Resume: %s | Score: %d | Matched Skills: %s", 
            fileName, score, matchedSkills);
    }
}
