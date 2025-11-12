@echo off
echo ========================================
echo Smart Resume Screening - JavaFX GUI
echo ========================================
echo.

REM Check if JavaFX is downloaded
if not exist "javafx-sdk-17.0.2\lib" (
    echo JavaFX SDK not found. Downloading...
    echo.
    echo Please download JavaFX SDK 17 from:
    echo https://gluonhq.com/products/javafx/
    echo.
    echo Extract it to the project folder as "javafx-sdk-17.0.2"
    echo Or run: setup_and_run_javafx.ps1
    pause
    exit /b 1
)

REM Create bin directory if needed
if not exist "bin" mkdir bin

echo Compiling Java files...
javac --module-path javafx-sdk-17.0.2\lib --add-modules javafx.controls,javafx.fxml -d bin src\Resume.java src\ResumeScreenerApp.java

if %ERRORLEVEL% NEQ 0 (
    echo.
    echo Compilation failed!
    pause
    exit /b 1
)

echo.
echo Launching JavaFX Application...
echo.
java --module-path javafx-sdk-17.0.2\lib --add-modules javafx.controls,javafx.fxml -cp bin ResumeScreenerApp

pause
