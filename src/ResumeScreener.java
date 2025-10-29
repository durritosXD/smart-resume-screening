import java.io.*;
import java.nio.file.*;
import java.util.*;
import java.util.stream.*;

public class ResumeScreener {
    private List<String> requiredSkills;
    private List<Resume> resumes;

    public ResumeScreener() {
        this.requiredSkills = new ArrayList<>();
        this.resumes = new ArrayList<>();
    }

    public void loadJobDescription(String filePath) throws IOException {
        List<String> lines = Files.readAllLines(Paths.get(filePath));
        for (String line : lines) {
            if (!line.trim().isEmpty()) {
                requiredSkills.add(line.trim());
            }
        }
        System.out.println("Loaded " + requiredSkills.size() + " required skills");
    }

    public void loadResumes(String folderPath) throws IOException {
        File folder = new File(folderPath);
        if (!folder.exists()) {
            System.out.println("Creating resumes folder...");
            folder.mkdirs();
            return;
        }

        File[] files = folder.listFiles((dir, name) -> name.endsWith(".txt"));
        if (files == null || files.length == 0) {
            System.out.println("No resume files found in " + folderPath);
            return;
        }

        for (File file : files) {
            String content = new String(Files.readAllBytes(file.toPath()));
            Resume resume = new Resume(file.getName(), content);
            resume.calculateScore(requiredSkills);
            resumes.add(resume);
        }
        System.out.println("Loaded " + resumes.size() + " resumes");
    }

    public List<Resume> getResumes() {
        return resumes;
    }

    public void displayResults() {
        if (resumes.isEmpty()) {
            System.out.println("\nNo resumes to display!");
            return;
        }

        // Sort by score (highest first)
        resumes.sort((r1, r2) -> Integer.compare(r2.getScore(), r1.getScore()));

        System.out.println("\n" + "=".repeat(70));
        System.out.println("RESUME SCREENING RESULTS");
        System.out.println("=".repeat(70));

        int rank = 1;
        for (Resume resume : resumes) {
            System.out.println("\nRank #" + rank++);
            System.out.println(resume);
            System.out.println("-".repeat(70));
        }

        // Summary statistics
        System.out.println("\n" + "=".repeat(70));
        System.out.println("SUMMARY");
        System.out.println("=".repeat(70));
        System.out.println("Total Resumes Screened: " + resumes.size());
        System.out.println("Required Skills: " + requiredSkills);
        
        if (!resumes.isEmpty()) {
            System.out.println("Highest Score: " + resumes.get(0).getScore());
            System.out.println("Top Candidate: " + resumes.get(0).getFileName());
        }
    }

    public static void main(String[] args) {
        try {
            ResumeScreener screener = new ResumeScreener();
            
            System.out.println("=== Smart Resume Screening System ===\n");
            
            // Load job description
            screener.loadJobDescription("job_description.txt");
            
            // Load resumes
            screener.loadResumes("resumes");
            
            // Display results
            screener.displayResults();
            
        } catch (IOException e) {
            System.err.println("Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
