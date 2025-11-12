@echo off
echo Downloading JavaFX SDK...
echo.

powershell -Command "& {[Net.ServicePointManager]::SecurityProtocol = [Net.SecurityProtocolType]::Tls12; $ProgressPreference = 'SilentlyContinue'; Invoke-WebRequest -Uri 'https://download2.gluonhq.com/openjfx/17.0.2/openjfx-17.0.2_windows-x64_bin-sdk.zip' -OutFile 'javafx.zip'}"

if exist javafx.zip (
    echo Download complete! Extracting...
    powershell -Command "Expand-Archive -Path 'javafx.zip' -DestinationPath '.' -Force"
    del javafx.zip
    echo.
    echo JavaFX SDK installed successfully!
    echo.
    echo Now compiling and running the application...
    echo.
    
    REM Compile
    javac --module-path javafx-sdk-17.0.2\lib --add-modules javafx.controls,javafx.fxml -d bin src\Resume.java src\ResumeScreenerApp.java
    
    if %ERRORLEVEL% EQU 0 (
        echo Compilation successful!
        echo.
        echo Launching JavaFX Application...
        echo.
        java --module-path javafx-sdk-17.0.2\lib --add-modules javafx.controls,javafx.fxml -cp bin ResumeScreenerApp
    ) else (
        echo Compilation failed!
    )
) else (
    echo Download failed!
    echo.
    echo Please manually download from:
    echo https://gluonhq.com/products/javafx/
)

pause
