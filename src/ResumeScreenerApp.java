import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import java.io.*;
import java.nio.file.*;
import java.util.*;

public class ResumeScreenerApp extends Application {
    private TextArea jobDescriptionArea;
    private TextArea resultsArea;
    private ListView<String> resumeListView;
    private List<File> selectedResumes = new ArrayList<>();
    
    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Smart Resume Screening System");
        
        // Main layout
        BorderPane mainLayout = new BorderPane();
        mainLayout.setPadding(new Insets(15));
        
        // Top section - Job Description
        VBox topSection = createJobDescriptionSection();
        
        // Center section - Resume List
        VBox centerSection = createResumeSection();
        
        // Bottom section - Results
        VBox bottomSection = createResultsSection();
        
        // Control buttons
        HBox controlButtons = createControlButtons();
        
        // Assemble layout
        VBox leftPanel = new VBox(10, topSection, centerSection);
        leftPanel.setPrefWidth(400);
        
        mainLayout.setLeft(leftPanel);
        mainLayout.setCenter(bottomSection);
        mainLayout.setBottom(controlButtons);
        
        Scene scene = new Scene(mainLayout, 1000, 700);
        primaryStage.setScene(scene);
        primaryStage.show();
        
        // Load default job description
        loadDefaultJobDescription();
    }
    
    private VBox createJobDescriptionSection() {
        VBox section = new VBox(10);
        section.setPadding(new Insets(10));
        section.setStyle("-fx-border-color: #cccccc; -fx-border-radius: 5; -fx-background-color: #f9f9f9;");
        
        Label title = new Label("Job Requirements");
        title.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");
        
        jobDescriptionArea = new TextArea();
        jobDescriptionArea.setPromptText("Enter required skills (one per line)...");
        jobDescriptionArea.setPrefRowCount(8);
        jobDescriptionArea.setWrapText(true);
        
        Button loadButton = new Button("Load from File");
        loadButton.setOnAction(e -> loadJobDescriptionFromFile());
        
        section.getChildren().addAll(title, jobDescriptionArea, loadButton);
        return section;
    }
    
    private VBox createResumeSection() {
        VBox section = new VBox(10);
        section.setPadding(new Insets(10));
        section.setStyle("-fx-border-color: #cccccc; -fx-border-radius: 5; -fx-background-color: #f9f9f9;");
        
        Label title = new Label("Resumes");
        title.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");
        
        resumeListView = new ListView<>();
        resumeListView.setPrefHeight(200);
        
        HBox buttonBox = new HBox(10);
        Button addButton = new Button("Add Resumes");
        addButton.setOnAction(e -> addResumes());
        
        Button removeButton = new Button("Remove Selected");
        removeButton.setOnAction(e -> removeSelectedResume());
        
        Button clearButton = new Button("Clear All");
        clearButton.setOnAction(e -> clearAllResumes());
        
        buttonBox.getChildren().addAll(addButton, removeButton, clearButton);
        
        section.getChildren().addAll(title, resumeListView, buttonBox);
        return section;
    }
    
    private VBox createResultsSection() {
        VBox section = new VBox(10);
        section.setPadding(new Insets(10));
        section.setStyle("-fx-border-color: #cccccc; -fx-border-radius: 5; -fx-background-color: #f9f9f9;");
        
        Label title = new Label("Screening Results");
        title.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");
        
        resultsArea = new TextArea();
        resultsArea.setEditable(false);
        resultsArea.setWrapText(true);
        resultsArea.setStyle("-fx-font-family: 'Courier New'; -fx-font-size: 12px;");
        
        section.getChildren().addAll(title, resultsArea);
        VBox.setVgrow(resultsArea, Priority.ALWAYS);
        
        return section;
    }
    
    private HBox createControlButtons() {
        HBox buttonBox = new HBox(15);
        buttonBox.setPadding(new Insets(10, 0, 0, 0));
        buttonBox.setAlignment(Pos.CENTER);
        
        Button screenButton = new Button("Screen Resumes");
        screenButton.setStyle("-fx-font-size: 14px; -fx-padding: 10 30;");
        screenButton.setOnAction(e -> screenResumes());
        
        Button clearResultsButton = new Button("Clear Results");
        clearResultsButton.setOnAction(e -> resultsArea.clear());
        
        buttonBox.getChildren().addAll(screenButton, clearResultsButton);
        return buttonBox;
    }
    
    private void loadDefaultJobDescription() {
        try {
            File jobFile = new File("job_description.txt");
            if (jobFile.exists()) {
                String content = new String(Files.readAllBytes(jobFile.toPath()));
                jobDescriptionArea.setText(content);
            }
        } catch (IOException e) {
            showError("Could not load job_description.txt");
        }
    }
    
    private void loadJobDescriptionFromFile() {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Select Job Description File");
        fileChooser.getExtensionFilters().add(
            new FileChooser.ExtensionFilter("Text Files", "*.txt")
        );
        
        File file = fileChooser.showOpenDialog(null);
        if (file != null) {
            try {
                String content = new String(Files.readAllBytes(file.toPath()));
                jobDescriptionArea.setText(content);
            } catch (IOException e) {
                showError("Error reading file: " + e.getMessage());
            }
        }
    }
    
    private void addResumes() {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Select Resume Files");
        fileChooser.getExtensionFilters().addAll(
            new FileChooser.ExtensionFilter("All Supported", "*.txt", "*.pdf", "*.docx"),
            new FileChooser.ExtensionFilter("Text Files", "*.txt"),
            new FileChooser.ExtensionFilter("PDF Files", "*.pdf"),
            new FileChooser.ExtensionFilter("Word Files", "*.docx")
        );
        
        List<File> files = fileChooser.showOpenMultipleDialog(null);
        if (files != null) {
            for (File file : files) {
                if (!selectedResumes.contains(file)) {
                    selectedResumes.add(file);
                    resumeListView.getItems().add(file.getName());
                }
            }
        }
    }
    
    private void removeSelectedResume() {
        int selectedIndex = resumeListView.getSelectionModel().getSelectedIndex();
        if (selectedIndex >= 0) {
            selectedResumes.remove(selectedIndex);
            resumeListView.getItems().remove(selectedIndex);
        }
    }
    
    private void clearAllResumes() {
        selectedResumes.clear();
        resumeListView.getItems().clear();
    }
    
    private void screenResumes() {
        if (jobDescriptionArea.getText().trim().isEmpty()) {
            showError("Please enter job requirements!");
            return;
        }
        
        if (selectedResumes.isEmpty()) {
            showError("Please add at least one resume!");
            return;
        }
        
        try {
            // Parse job requirements
            List<String> requiredSkills = Arrays.asList(
                jobDescriptionArea.getText().split("\\r?\\n")
            );
            requiredSkills.removeIf(String::isEmpty);
            
            // Process resumes
            List<Resume> resumes = new ArrayList<>();
            for (File file : selectedResumes) {
                String content = new String(Files.readAllBytes(file.toPath()));
                Resume resume = new Resume(file.getName(), content, requiredSkills);
                resumes.add(resume);
            }
            
            // Sort by score
            resumes.sort((r1, r2) -> Integer.compare(r2.getScore(), r1.getScore()));
            
            // Display results
            displayResults(resumes, requiredSkills);
            
        } catch (Exception e) {
            showError("Error processing resumes: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    private void displayResults(List<Resume> resumes, List<String> requiredSkills) {
        StringBuilder results = new StringBuilder();
        results.append("======================================================================\n");
        results.append("                    RESUME SCREENING RESULTS\n");
        results.append("======================================================================\n\n");
        results.append("Total Resumes Screened: ").append(resumes.size()).append("\n");
        results.append("Required Skills: ").append(requiredSkills.size()).append("\n\n");
        
        for (int i = 0; i < resumes.size(); i++) {
            Resume resume = resumes.get(i);
            results.append("Rank #").append(i + 1).append("\n");
            results.append("Resume: ").append(resume.getFileName()).append("\n");
            results.append("Score: ").append(resume.getScore()).append("\n");
            results.append("Matched Skills: ").append(resume.getMatchedSkills()).append("\n");
            results.append("----------------------------------------------------------------------\n\n");
        }
        
        resultsArea.setText(results.toString());
    }
    
    private void showError(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Error");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
    
    public static void main(String[] args) {
        launch(args);
    }
}
