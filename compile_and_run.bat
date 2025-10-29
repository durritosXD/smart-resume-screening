@echo off
echo ====================================
echo Smart Resume Screening System
echo ====================================
echo.

echo [1/2] Compiling Java files...
javac -d bin src\*.java

if %errorlevel% neq 0 (
    echo.
    echo ERROR: Compilation failed!
    echo Please check your Java installation.
    pause
    exit /b 1
)

echo [2/2] Compilation successful!
echo.
echo Running Resume Screener...
echo.
java -cp bin ResumeScreener
echo.
echo ====================================
pause
