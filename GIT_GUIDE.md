# 📦 Git Setup Guide

## Quick Setup

### Option 1: Use the Setup Script
```bash
.\git_setup.bat
```

This will automatically:
- Find Git on your system
- Initialize the repository
- Add all files
- Create the first commit

### Option 2: Manual Setup

If Git is not in PATH, use the full path:

```bash
# Initialize repository
"C:\Program Files\Git\bin\git.exe" init

# Add all files
"C:\Program Files\Git\bin\git.exe" add .

# Create first commit
"C:\Program Files\Git\bin\git.exe" commit -m "Initial commit: Smart Resume Screening System"
```

## 🔧 Add Git to PATH (Permanent Fix)

1. **Find Git installation path**
   - Usually: `C:\Program Files\Git\bin`

2. **Add to PATH**
   - Right-click "This PC" → Properties
   - Advanced system settings → Environment Variables
   - Under "System Variables", find "Path"
   - Click "Edit" → "New"
   - Add: `C:\Program Files\Git\bin`
   - Click OK on all dialogs
   - **Restart your terminal/IDE**

3. **Verify**
   ```bash
   git --version
   ```

## 📤 Push to GitHub

### Step 1: Create GitHub Repository
1. Go to https://github.com/new
2. Repository name: `smart-resume-screening`
3. Description: `Java-based resume screening system with web interface`
4. Choose Public or Private
5. **Don't** initialize with README (we already have files)
6. Click "Create repository"

### Step 2: Connect and Push

```bash
# Add remote repository
git remote add origin https://github.com/YOUR_USERNAME/smart-resume-screening.git

# Rename branch to main
git branch -M main

# Push to GitHub
git push -u origin main
```

## 📝 Common Git Commands

```bash
# Check status
git status

# Add specific file
git add filename.txt

# Add all files
git add .

# Commit changes
git commit -m "Your commit message"

# Push to GitHub
git push

# Pull latest changes
git pull

# View commit history
git log

# Create new branch
git checkout -b feature-name

# Switch branch
git checkout main
```

## 📋 Project Files Included

Your repository will include:
- ✅ Source code (`src/`)
- ✅ Web interface (`web/`)
- ✅ Sample data (`resumes/`, `job_description.txt`)
- ✅ Run scripts (`.bat`, `.ps1`)
- ✅ Documentation (`README.md`, guides)
- ❌ Compiled files (excluded via `.gitignore`)

## 🎓 For Your Mini Project

### Good Commit Messages:
```bash
git commit -m "Add resume screening algorithm"
git commit -m "Create web interface with form"
git commit -m "Implement REST API endpoints"
git commit -m "Add documentation and setup guides"
git commit -m "Fix scoring calculation bug"
```

### Repository Description for GitHub:
```
Smart Resume Screening System

A Java-based application that automatically screens and ranks resumes 
based on job requirements. Features include:
- Keyword-based matching algorithm
- Web interface for adding resumes
- REST API backend
- Real-time screening and ranking
- Modern responsive UI

Technologies: Java, HTML/CSS/JavaScript, HTTP Server, File I/O
```

## 🔒 .gitignore Explained

The `.gitignore` file excludes:
- `bin/` - Compiled .class files (regenerated on build)
- `.vscode/`, `.idea/` - IDE-specific settings
- `*.log` - Log files
- OS files like `.DS_Store`, `Thumbs.db`

## 🚀 Quick Reference

```bash
# First time setup
git init
git add .
git commit -m "Initial commit"
git remote add origin YOUR_GITHUB_URL
git push -u origin main

# Regular workflow
git add .
git commit -m "Description of changes"
git push
```

## 🐛 Troubleshooting

### "git is not recognized"
- Git not in PATH
- Use full path: `"C:\Program Files\Git\bin\git.exe"`
- Or run `git_setup.bat` which finds Git automatically

### "Permission denied (publickey)"
- Set up SSH key or use HTTPS
- For HTTPS: `https://github.com/username/repo.git`
- GitHub may ask for username/password or personal access token

### "Repository not found"
- Check the remote URL: `git remote -v`
- Make sure repository exists on GitHub
- Check spelling of username and repo name

---

**Ready to push your project to GitHub!** 🎉
