# 🚀 Quick Start Guide

## One-Click Launch (Recommended)

### Windows Users
1. **Double-click** `RUN_APP.bat`
2. If JavaFX is not installed, it will download automatically
3. The GUI will launch!

### Alternative: PowerShell
```powershell
powershell -ExecutionPolicy Bypass -File setup_and_run_javafx.ps1
```

---

## ✅ What You Need

- **Java JDK 11 or higher** - [Download here](https://www.oracle.com/java/technologies/downloads/)
- **JavaFX SDK 17** - Automatically downloaded by scripts

### Verify Java Installation
```bash
java -version
```
Should show version 11 or higher.

---

## 📖 How to Use

### Step 1: Launch the App
- Run `RUN_APP.bat` or the PowerShell script
- Wait for the GUI window to appear

### Step 2: Add Job Requirements
- The app loads `job_description.txt` automatically
- Or manually enter required skills (one per line)

### Step 3: Add Resumes
- Click **"Add Resumes"** button
- Select resume files (.txt, .pdf, .docx)
- Multiple files can be selected at once

### Step 4: Screen Candidates
- Click **"Screen Resumes"** button
- View results ranked by match score
- See which skills matched for each candidate

---

## 🎯 Features

✅ **Modern GUI** - Clean, intuitive interface  
✅ **Multi-format Support** - .txt, .pdf, .docx files  
✅ **Auto-setup** - Downloads JavaFX automatically  
✅ **Real-time Results** - Instant screening and ranking  
✅ **Easy Management** - Add/remove resumes with clicks  

---

## 🐛 Troubleshooting

### Problem: "javac is not recognized"
**Solution:** Install Java JDK 11+ and add to PATH

### Problem: "JavaFX runtime components are missing"
**Solution:** Run `setup_and_run_javafx.ps1` to auto-download JavaFX

### Problem: GUI doesn't launch
**Solution:** 
1. Check Java version: `java -version` (must be 11+)
2. Verify `javafx-sdk-17.0.2\lib` folder exists
3. Re-run setup script

### Problem: Compilation errors
**Solution:** 
1. Ensure all files are in `src\` folder
2. Delete `bin` folder and try again
3. Check Java version compatibility

---

## 📁 Project Files

```
mini project oops/
├── RUN_APP.bat              ← DOUBLE-CLICK THIS!
├── setup_and_run_javafx.ps1 ← Alternative launcher
├── src/
│   ├── Resume.java
│   └── ResumeScreenerApp.java
├── resumes/                 ← Sample resumes
├── job_description.txt      ← Job requirements
└── javafx-sdk-17.0.2/       ← Auto-downloaded
```

---

## 💡 Tips

- **Add sample resumes** in the `resumes/` folder
- **Edit job_description.txt** to customize required skills
- **Use .txt files** for easiest resume format
- **PDF/DOCX support** requires additional parsing

---

## 🎓 For Developers

### Manual Compilation
```bash
javac --module-path javafx-sdk-17.0.2\lib --add-modules javafx.controls,javafx.fxml -d bin src\Resume.java src\ResumeScreenerApp.java
```

### Manual Run
```bash
java --module-path javafx-sdk-17.0.2\lib --add-modules javafx.controls,javafx.fxml -cp bin ResumeScreenerApp
```

### Command-Line Mode (No GUI)
```bash
javac -d bin src\Resume.java src\ResumeScreener.java
java -cp bin ResumeScreener
```

---

## 📞 Need Help?

Check the full README.md for detailed documentation.
