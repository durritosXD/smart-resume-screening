# Smart Resume Screening - JavaFX Setup and Run Script
Write-Host "========================================" -ForegroundColor Cyan
Write-Host "Smart Resume Screening - JavaFX GUI" -ForegroundColor Cyan
Write-Host "========================================" -ForegroundColor Cyan
Write-Host ""

$javafxVersion = "17.0.2"
$javafxUrl = "https://download2.gluonhq.com/openjfx/17.0.2/openjfx-17.0.2_windows-x64_bin-sdk.zip"
$javafxZip = "javafx-sdk.zip"
$javafxDir = "javafx-sdk-17.0.2"
$javafxLib = "$javafxDir\lib"

# Check if JavaFX is already downloaded
if (-not (Test-Path $javafxDir)) {
    Write-Host "JavaFX SDK not found. Downloading..." -ForegroundColor Yellow
    Write-Host ""
    
    try {
        # Download JavaFX
        Write-Host "Downloading JavaFX SDK $javafxVersion..." -ForegroundColor Green
        Invoke-WebRequest -Uri $javafxUrl -OutFile $javafxZip -UseBasicParsing
        
        Write-Host "Extracting JavaFX SDK..." -ForegroundColor Green
        Expand-Archive -Path $javafxZip -DestinationPath "." -Force
        
        # Clean up
        Remove-Item $javafxZip -Force
        
        Write-Host "JavaFX SDK downloaded successfully!" -ForegroundColor Green
        Write-Host ""
    }
    catch {
        Write-Host "Error downloading JavaFX: $_" -ForegroundColor Red
        Write-Host ""
        Write-Host "Please manually download JavaFX SDK 17 from:" -ForegroundColor Yellow
        Write-Host "https://gluonhq.com/products/javafx/" -ForegroundColor Yellow
        Write-Host "Extract it to the project folder" -ForegroundColor Yellow
        pause
        exit 1
    }
}
else {
    Write-Host "JavaFX SDK found!" -ForegroundColor Green
    Write-Host ""
}

# Create bin directory if it doesn't exist
if (-not (Test-Path "bin")) {
    New-Item -ItemType Directory -Path "bin" | Out-Null
}

# Compile Java files
Write-Host "Compiling Java files..." -ForegroundColor Yellow
$compileCmd = "javac --module-path `"$javafxLib`" --add-modules javafx.controls,javafx.fxml -d bin src\Resume.java src\ResumeScreenerApp.java"
Invoke-Expression $compileCmd

if ($LASTEXITCODE -ne 0) {
    Write-Host ""
    Write-Host "Compilation failed!" -ForegroundColor Red
    pause
    exit 1
}

Write-Host "Compilation successful!" -ForegroundColor Green
Write-Host ""
Write-Host "Launching JavaFX Application..." -ForegroundColor Cyan
Write-Host ""

# Run the application
$runCmd = "java --module-path `"$javafxLib`" --add-modules javafx.controls,javafx.fxml -cp bin ResumeScreenerApp"
Invoke-Expression $runCmd

Write-Host ""
Write-Host "Application closed." -ForegroundColor Cyan
