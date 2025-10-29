# 🚀 Complete Setup Guide - Smart Resume Screening System

## Step 1: Install Java JDK

### For Windows:

1. **Download Java JDK**
   - Visit: https://www.oracle.com/java/technologies/downloads/
   - Download "Windows x64 Installer" (JDK 17 or later recommended)
   - File will be named like: `jdk-17_windows-x64_bin.exe`

2. **Install Java**
   - Run the downloaded installer
   - Click "Next" through the installation wizard
   - Note the installation path (usually `C:\Program Files\Java\jdk-17`)
   - Complete the installation

3. **Set Environment Variables**
   
   **Option A: Automatic (Recommended)**
   - Open PowerShell as Administrator
   - Run these commands:
   ```powershell
   [System.Environment]::SetEnvironmentVariable("JAVA_HOME", "C:\Program Files\Java\jdk-17", "Machine")
   $path = [System.Environment]::GetEnvironmentVariable("Path", "Machine")
   [System.Environment]::SetEnvironmentVariable("Path", "$path;%JAVA_HOME%\bin", "Machine")
   ```
   
   **Option B: Manual**
   - Right-click "This PC" → Properties
   - Click "Advanced system settings"
   - Click "Environment Variables"
   - Under "System Variables":
     - Click "New"
     - Variable name: `JAVA_HOME`
     - Variable value: `C:\Program Files\Java\jdk-17` (your JDK path)
   - Find "Path" variable, click "Edit"
     - Click "New"
     - Add: `%JAVA_HOME%\bin`
   - Click OK on all dialogs
   - **RESTART your computer or terminal**

4. **Verify Installation**
   - Open a NEW Command Prompt or PowerShell
   - Run:
   ```bash
   java -version
   javac -version
   ```
   - You should see version information

## Step 2: Run the Project

### Quick Start (After Java is installed):

1. **Navigate to project folder**
   ```bash
   cd "e:\mini project oops"
   ```

2. **Run the one-click script**
   - Double-click `compile_and_run.bat`
   - OR run in terminal:
   ```bash
   .\compile_and_run.bat
   ```

### Manual Execution:

```bash
# Create bin directory
mkdir bin

# Compile
javac -d bin src\*.java

# Run
java -cp bin ResumeScreener
```

## Step 3: Customize for Your Use

### Add Your Job Requirements:
Edit `job_description.txt`:
```
Java
Python
Machine Learning
Docker
Kubernetes
```

### Add Your Resumes:
1. Create `.txt` files in `resumes/` folder
2. Copy-paste resume content
3. Save with candidate name (e.g., `john_doe.txt`)

### Run Again:
```bash
.\compile_and_run.bat
```

## 📊 Expected Output

```
=== Smart Resume Screening System ===

Loaded 10 required skills
Loaded 3 resumes

======================================================================
RESUME SCREENING RESULTS
======================================================================

Rank #1
Resume: candidate3.txt | Score: 90 | Matched Skills: [Java, Python, SQL, ...]
----------------------------------------------------------------------

Rank #2
Resume: candidate1.txt | Score: 70 | Matched Skills: [Java, Python, Git, ...]
----------------------------------------------------------------------

======================================================================
SUMMARY
======================================================================
Total Resumes Screened: 3
Required Skills: [Java, Python, SQL, Spring Boot, ...]
Highest Score: 90
Top Candidate: candidate3.txt
```

## 🐛 Common Issues

### Issue 1: "javac is not recognized"
**Solution:** Java not installed or not in PATH
- Follow Step 1 completely
- Restart terminal/computer after setting environment variables
- Verify with `java -version`

### Issue 2: "No resumes to display"
**Solution:** No resume files found
- Add `.txt` files to `resumes/` folder
- Ensure files have `.txt` extension

### Issue 3: "Cannot find or load main class"
**Solution:** Compilation issue
- Delete `bin` folder
- Run `compile.bat` again
- Check for compilation errors

### Issue 4: Compilation errors
**Solution:** 
- Ensure all files are in correct folders:
  - `src/Resume.java`
  - `src/ResumeScreener.java`
- Check Java version is 8+

## 🎯 Project Components Explained

### 1. **Resume.java**
- Represents a single resume
- Stores: filename, content, score, matched skills
- Method: `calculateScore()` - matches skills and assigns points

### 2. **ResumeScreener.java**
- Main application logic
- Loads job requirements from file
- Processes all resumes
- Ranks and displays results

### 3. **job_description.txt**
- Input file with required skills
- One skill per line
- Case-insensitive matching

### 4. **resumes/ folder**
- Contains candidate resume files
- Text format (.txt)
- Can add unlimited resumes

## 📈 Scoring System

- **10 points** per matched skill
- Skills are matched case-insensitively
- Partial word matching (e.g., "Java" matches "JavaScript")

### To modify scoring:
Edit `Resume.java`, line 21:
```java
score += 10; // Change this value
```

## 🔧 Advanced Customization

### Add Experience Weighting:
```java
// In Resume.java
if (content.contains("5+ years") || content.contains("senior")) {
    score += 20; // Bonus for experience
}
```

### Add Education Bonus:
```java
if (content.contains("master") || content.contains("phd")) {
    score += 15;
}
```

## 📚 Learning Resources

- Java File I/O: https://docs.oracle.com/javase/tutorial/essential/io/
- Java Collections: https://docs.oracle.com/javase/tutorial/collections/
- OOP Concepts: https://docs.oracle.com/javase/tutorial/java/concepts/

## ✅ Checklist

- [ ] Java JDK installed
- [ ] Environment variables set
- [ ] Terminal restarted
- [ ] `java -version` works
- [ ] `javac -version` works
- [ ] Project files in correct folders
- [ ] Job description file created
- [ ] Resume files added
- [ ] Compilation successful
- [ ] Program runs without errors

## 🎓 For Your Mini Project Presentation

### Key Points to Highlight:
1. **Problem Statement**: Manual resume screening is time-consuming
2. **Solution**: Automated keyword-based screening
3. **Technology**: Pure Java (no external dependencies)
4. **Algorithm**: String matching with scoring system
5. **OOP Concepts**: Classes, objects, encapsulation
6. **Features**: File I/O, sorting, data processing

### Demo Flow:
1. Show job requirements file
2. Show sample resumes
3. Run the application
4. Explain the ranking results
5. Show how to add new resumes

## 📞 Need Help?

If you encounter issues:
1. Check Java installation: `java -version`
2. Verify file structure matches the guide
3. Read error messages carefully
4. Check README.md for troubleshooting

---

**Good luck with your mini project! 🎉**
