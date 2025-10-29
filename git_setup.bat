@echo off
echo ====================================
echo Git Repository Setup
echo ====================================
echo.

REM Try to find Git
set "GIT_CMD=git"

where git >nul 2>&1
if %errorlevel% equ 0 goto :init

echo Searching for Git...

if exist "C:\Program Files\Git\bin\git.exe" (
    set "GIT_CMD=C:\Program Files\Git\bin\git.exe"
    goto :init
)

if exist "C:\Program Files (x86)\Git\bin\git.exe" (
    set "GIT_CMD=C:\Program Files (x86)\Git\bin\git.exe"
    goto :init
)

echo ERROR: Git not found!
echo Please add Git to your PATH or reinstall Git
pause
exit /b 1

:init
echo Found Git!
echo.

REM Initialize repository
echo [1/5] Initializing Git repository...
"%GIT_CMD%" init

echo [2/5] Adding files...
"%GIT_CMD%" add .

echo [3/5] Creating first commit...
"%GIT_CMD%" commit -m "Initial commit: Smart Resume Screening System"

echo.
echo ====================================
echo Git repository created successfully!
echo ====================================
echo.
echo Next steps:
echo 1. Create a repository on GitHub
echo 2. Run these commands:
echo.
echo    git remote add origin YOUR_GITHUB_URL
echo    git branch -M main
echo    git push -u origin main
echo.
pause
