@echo off
echo ========================================
echo Setup Verification Script
echo ========================================
echo.

echo [1/5] Checking Java installation...
java -version 2>&1 | findstr /C:"version"
if %ERRORLEVEL% NEQ 0 (
    echo [ERROR] Java is not installed or not in PATH
    echo Please install Java JDK 11 or higher
    goto :error
)
echo [OK] Java is installed
echo.

echo [2/5] Checking Java compiler...
javac -version 2>&1 | findstr /C:"javac"
if %ERRORLEVEL% EQU 0 (
    echo [OK] Java compiler found
) else (
    echo [ERROR] Java compiler ^(javac^) not found
    echo Please install Java JDK ^(not just JRE^)
    goto :error
)
echo.

echo [3/5] Checking JavaFX SDK...
if not exist "javafx-sdk-17.0.2\lib" (
    echo [ERROR] JavaFX SDK not found
    echo Run setup_and_run_javafx.ps1 to download it
    goto :error
)
echo [OK] JavaFX SDK found
echo.

echo [4/5] Checking source files...
if not exist "src\Resume.java" (
    echo [ERROR] Resume.java not found
    goto :error
)
if not exist "src\ResumeScreenerApp.java" (
    echo [ERROR] ResumeScreenerApp.java not found
    goto :error
)
echo [OK] Source files found
echo.

echo [5/5] Checking project structure...
if not exist "resumes" mkdir resumes
if not exist "bin" mkdir bin
echo [OK] Project structure verified
echo.

echo ========================================
echo All checks passed!
echo ========================================
echo.
echo Your system is ready to run the application.
echo.
echo To launch the app, run: RUN_APP.bat
echo.
pause
exit /b 0

:error
echo.
echo ========================================
echo Setup verification FAILED
echo ========================================
echo.
echo Please fix the errors above and try again.
echo.
pause
exit /b 1
