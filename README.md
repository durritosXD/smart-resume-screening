# Smart Resume Screening System

A beginner-friendly Java application that automatically screens resumes based on job requirements.

## 📋 Prerequisites

- **Java JDK 8 or higher** installed on your system
- Basic knowledge of command line

### Check if Java is installed:
```bash
java -version
```

If not installed, download from: https://www.oracle.com/java/technologies/downloads/

## 📁 Project Structure

```
mini project oops/
├── src/
│   ├── Resume.java           # Resume model class
│   └── ResumeScreener.java   # Main screening logic
├── resumes/
│   ├── candidate1.txt        # Sample resume 1
│   ├── candidate2.txt        # Sample resume 2
│   └── candidate3.txt        # Sample resume 3
├── job_description.txt       # Required skills (one per line)
├── compile_and_run.bat       # One-click compile & run
├── compile.bat               # Compile only
└── run.bat                   # Run only
```

## 🚀 How to Run

### Method 1: PowerShell (Recommended for IDE)
```powershell
powershell -ExecutionPolicy Bypass -File run.ps1
```

### Method 2: Batch File (Works even if Java not in PATH)
1. Double-click `compile_and_run_fixed.bat`
2. View the results!

### Method 3: Original Batch (If Java is in PATH)
1. Double-click `compile_and_run.bat`
2. View the results!

### Method 4: Manual Command Line
```bash
# Compile
javac -d bin src\*.java

# Run
java -cp bin ResumeScreener
```

## 📝 How to Use

### 1. Add Job Requirements
Edit `job_description.txt` and add required skills (one per line):
```
Java
Python
SQL
Spring Boot
```

### 2. Add Resumes
Place resume files in the `resumes/` folder:
- Use `.txt` format for simplicity
- Include candidate skills, experience, and education

### 3. Run the Screener
Execute `compile_and_run.bat` to see ranked results!

## 📊 Output

The system will display:
- **Ranked candidates** by match score
- **Matched skills** for each candidate
- **Summary statistics**

Example output:
```
======================================================================
RESUME SCREENING RESULTS
======================================================================

Rank #1
Resume: candidate3.txt | Score: 90 | Matched Skills: [Java, Python, SQL, Spring Boot, REST API, Git, Problem Solving, Communication, Teamwork, Data Structures]
----------------------------------------------------------------------

Rank #2
Resume: candidate1.txt | Score: 70 | Matched Skills: [Java, Python, Problem Solving, Communication, Teamwork, Data Structures, Git]
----------------------------------------------------------------------
```

## 🎯 Features

- ✅ Simple keyword-based matching
- ✅ Automatic ranking by relevance
- ✅ No external dependencies required
- ✅ Easy to understand and modify
- ✅ Beginner-friendly code

## 🔧 Customization

### Change Scoring Logic
Edit `Resume.java`, line 21:
```java
score += 10; // Change points per skill
```

### Add More Criteria
Extend the `Resume` class to include:
- Years of experience
- Education level
- Certifications

## 🐛 Troubleshooting

### "javac is not recognized"
- Java is not installed or not in PATH
- Install Java JDK and add to system PATH

### "No resumes to display"
- Add `.txt` resume files to `resumes/` folder
- Check file extensions are `.txt`

### Compilation errors
- Ensure all `.java` files are in `src/` folder
- Check Java version compatibility

## 📚 Learning Objectives

This project demonstrates:
- File I/O operations
- Object-oriented programming
- Collections (ArrayList, List)
- String manipulation
- Sorting and comparison

## 🎓 Future Enhancements

- Add PDF/DOCX support
- Implement synonym matching
- Add weighted scoring
- Create GUI interface
- Export results to CSV

## 📄 License

Free to use for educational purposes.
