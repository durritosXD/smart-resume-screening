# Smart Resume Screening System

A modern JavaFX desktop application that automatically screens resumes based on job requirements with an intuitive graphical interface.

## 📋 Prerequisites

- **Java JDK 11 or higher** installed on your system
- **JavaFX SDK 17** (automatically downloaded by setup script)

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

### Method 1: Automated Setup (Recommended - Downloads JavaFX automatically)
```powershell
powershell -ExecutionPolicy Bypass -File setup_and_run_javafx.ps1
```

### Method 2: Quick Launch (If JavaFX already downloaded)
1. Double-click `run_javafx.bat`
2. The GUI application will launch!

### Method 3: Manual Setup
1. Download JavaFX SDK 17 from: https://gluonhq.com/products/javafx/
2. Extract to project folder as `javafx-sdk-17.0.2`
3. Run `run_javafx.bat`

### Method 4: Command Line Mode (No GUI)
```bash
# Compile
javac -d bin src\Resume.java src\ResumeScreener.java

# Run
java -cp bin ResumeScreener
```

## 📝 How to Use the JavaFX GUI

### 1. Launch the Application
Run the setup script or `run_javafx.bat` to open the GUI

### 2. Set Job Requirements
- Click the "Job Requirements" section
- Enter required skills (one per line)
- The app auto-loads from `job_description.txt` if available

### 3. Add Resumes
- Click "Add Resumes" button
- Select one or multiple resume files (.txt, .pdf, .docx)
- Files will appear in the resume list

### 4. Screen Candidates
- Click "Screen Resumes" button
- View ranked results with match scores
- See matched skills for each candidate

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

- ✅ **Modern JavaFX GUI** - Intuitive desktop interface
- ✅ **Multiple File Format Support** - .txt, .pdf, .docx resumes
- ✅ **Drag & Drop** - Easy resume management
- ✅ **Real-time Screening** - Instant results with ranking
- ✅ **Automatic Setup** - Script downloads JavaFX automatically
- ✅ **Keyword Matching** - Smart skill-based scoring
- ✅ **Beginner-friendly** - Clean, well-documented code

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

### "JavaFX runtime components are missing"
- JavaFX SDK not found or incorrectly placed
- Run `setup_and_run_javafx.ps1` to auto-download
- Or manually download and extract to project folder

### "javac is not recognized"
- Java JDK 11+ is not installed or not in PATH
- Download from: https://www.oracle.com/java/technologies/downloads/
- Add Java to system PATH

### GUI doesn't launch
- Ensure Java 11 or higher: `java -version`
- Verify JavaFX SDK is in `javafx-sdk-17.0.2` folder
- Check that `javafx-sdk-17.0.2\lib` contains .jar files

### Compilation errors
- Ensure all `.java` files are in `src/` folder
- Use Java 11 or higher for JavaFX compatibility

## 📚 Learning Objectives

This project demonstrates:
- **JavaFX GUI Development** - Desktop application with modern UI
- **Event-driven Programming** - Button clicks, file selection
- **File I/O operations** - Reading resumes and job descriptions
- **Object-oriented Programming** - Classes, inheritance, encapsulation
- **Collections** - ArrayList, List manipulation
- **String manipulation** - Parsing and matching skills
- **Sorting and comparison** - Ranking candidates

## 🎓 Future Enhancements

- ✅ ~~PDF/DOCX support~~ (Already implemented!)
- ✅ ~~GUI interface~~ (JavaFX GUI complete!)
- Add synonym matching for skills
- Implement weighted scoring by skill importance
- Export results to CSV/Excel
- Add resume templates
- Machine learning-based matching

## 📄 License

Free to use for educational purposes.
