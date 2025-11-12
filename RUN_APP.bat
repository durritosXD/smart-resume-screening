@echo off
REM ========================================
REM Smart Resume Screening - JavaFX GUI
REM One-Click Setup and Run
REM ========================================

echo.
echo ========================================
echo Smart Resume Screening System
echo JavaFX GUI Application
echo ========================================
echo.

REM Check if JavaFX SDK exists
if exist "javafx-sdk-17.0.2\lib" (
    echo [OK] JavaFX SDK found!
    goto :compile
)

echo [INFO] JavaFX SDK not found. Starting automatic setup...
echo.
echo This will download JavaFX SDK 17.0.2 (~50MB)
echo.
pause

REM Run PowerShell setup script
powershell -ExecutionPolicy Bypass -File setup_and_run_javafx.ps1
goto :end

:compile
echo [INFO] Compiling Java files...
echo.

REM Create bin directory if it doesn't exist
if not exist "bin" mkdir bin

REM Compile with JavaFX
javac --module-path "javafx-sdk-17.0.2\lib" --add-modules javafx.controls,javafx.fxml -d bin src\Resume.java src\ResumeScreenerApp.java

if %ERRORLEVEL% NEQ 0 (
    echo.
    echo [ERROR] Compilation failed!
    echo Please ensure Java JDK 11 or higher is installed.
    echo.
    pause
    exit /b 1
)

echo [OK] Compilation successful!
echo.
echo [INFO] Launching JavaFX Application...
echo.

REM Run the JavaFX application
java --module-path "javafx-sdk-17.0.2\lib" --add-modules javafx.controls,javafx.fxml -cp bin ResumeScreenerApp

:end
echo.
echo Application closed.
pause
