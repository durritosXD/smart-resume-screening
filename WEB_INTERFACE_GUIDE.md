# 🌐 Web Interface Guide

## ✅ Your Web Application is Running!

The web server has been started successfully at: **http://localhost:8080**

## 🚀 How to Start the Web Interface

### Option 1: PowerShell (Recommended)
```powershell
powershell -ExecutionPolicy Bypass -File run_web.ps1
```

### Option 2: Batch File
```bash
.\run_web.bat
```

### Option 3: Double-click
- Double-click `run_web.bat` or `run_web.ps1`

## 📱 Using the Web Interface

### 1. **Add Resume Tab**
Fill out the form to add a new candidate:
- **Candidate Name** (required)
- **Email** (required)
- **Phone** (optional)
- **Objective** (optional)
- **Education** (required)
- **Skills** (required) - One skill per line
- **Experience** (optional)
- **Projects** (optional)

Click **"Save Resume"** to add the candidate.

### 2. **View Results Tab**
- Click **"Run Screening"** to analyze all resumes
- See ranked candidates with scores
- View matched skills for each candidate

### 3. **Job Requirements Tab**
- Edit the required skills (one per line)
- Click **"Save Requirements"** to update

## 🎯 Features

✅ **Easy Form Interface** - No need to manually create text files  
✅ **Real-time Screening** - Run analysis with one click  
✅ **Visual Results** - See rankings and scores beautifully displayed  
✅ **Edit Job Requirements** - Update skills directly from browser  
✅ **Responsive Design** - Works on desktop and mobile  

## 📊 How It Works

1. **Add Resumes**: Fill the form → Data saved as `.txt` in `resumes/` folder
2. **Set Requirements**: Define skills → Saved to `job_description.txt`
3. **Run Screening**: Click button → Java backend processes resumes
4. **View Results**: See ranked candidates with match scores

## 🛠️ Technical Details

### Frontend
- **HTML5** - Structure
- **CSS3** - Modern styling with gradients
- **JavaScript** - Form handling and API calls

### Backend
- **Java HTTP Server** - Built-in `com.sun.net.httpserver`
- **REST API** - JSON endpoints for CRUD operations
- **File I/O** - Saves resumes and job requirements

### API Endpoints
- `POST /api/save-resume` - Save new resume
- `POST /api/save-job-requirements` - Update job requirements
- `GET /api/get-job-requirements` - Get current requirements
- `GET /api/run-screening` - Run screening and get results

## 📁 Project Structure

```
e:\mini project oops\
├── web\
│   ├── index.html          # Main web page
│   ├── style.css           # Styling
│   └── script.js           # Frontend logic
├── src\
│   ├── WebServer.java      # HTTP server + API
│   ├── ResumeScreener.java # Screening logic
│   └── Resume.java         # Resume model
├── resumes\                # Auto-created resume files
├── job_description.txt     # Job requirements
├── run_web.ps1            # Start web server (PowerShell)
└── run_web.bat            # Start web server (Batch)
```

## 🎨 Screenshots

### Add Resume Form
- Clean, modern interface
- Purple gradient background
- Easy-to-fill form fields

### Results Display
- Ranked candidates
- Color-coded scores
- Matched skills as tags

## 🔧 Customization

### Change Port
Edit `WebServer.java`, line 10:
```java
private static final int PORT = 8080; // Change to your port
```

### Change Styling
Edit `web/style.css` to customize colors, fonts, etc.

### Add More Fields
1. Add input field in `web/index.html`
2. Update form handler in `web/script.js`
3. Modify resume format in backend

## 🐛 Troubleshooting

### Server won't start
- Check if port 8080 is already in use
- Try a different port in `WebServer.java`
- Make sure Java is installed

### Can't access http://localhost:8080
- Verify server is running (check terminal output)
- Try http://127.0.0.1:8080 instead
- Check firewall settings

### Form submission fails
- Check browser console for errors (F12)
- Verify server is running
- Check file permissions for `resumes/` folder

### No results showing
- Make sure you've added resumes first
- Check that `job_description.txt` has skills
- Click "Run Screening" button

## 🎓 For Your Mini Project Demo

### Demo Flow:
1. **Start Server**: Run `run_web.ps1`
2. **Open Browser**: Visit http://localhost:8080
3. **Show Job Requirements**: Navigate to Job Requirements tab
4. **Add Resume**: Fill form and save a candidate
5. **Run Screening**: Click "Run Screening" button
6. **Show Results**: Display ranked candidates

### Key Points to Highlight:
- **Full-stack application** (Frontend + Backend)
- **RESTful API** design
- **File I/O operations** in Java
- **Modern web interface** with responsive design
- **OOP principles** (classes, objects, encapsulation)
- **Real-world application** solving HR problem

## 📚 Technologies Used

- **Java 17** - Backend logic
- **HTTP Server** - Built-in Java web server
- **HTML5/CSS3** - Frontend structure and styling
- **JavaScript** - Client-side logic
- **REST API** - Communication between frontend and backend
- **JSON** - Data format
- **File I/O** - Data persistence

## ⚡ Quick Commands

```powershell
# Start web server
powershell -ExecutionPolicy Bypass -File run_web.ps1

# Stop server
# Press Ctrl+C in the terminal

# Run command-line version (no web)
powershell -ExecutionPolicy Bypass -File run.ps1
```

## 🌟 Advantages Over Command-Line

✅ **User-Friendly** - No need to create text files manually  
✅ **Visual Feedback** - See results in a nice format  
✅ **Accessible** - Anyone can use it, no technical knowledge needed  
✅ **Professional** - Looks like a real application  
✅ **Interactive** - Immediate feedback and results  

---

**Enjoy your web-based resume screening system!** 🎉

**Access it at: http://localhost:8080**
