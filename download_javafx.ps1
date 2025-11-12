Write-Host "Downloading JavaFX SDK..." -ForegroundColor Cyan

$url = "https://download2.gluonhq.com/openjfx/17.0.2/openjfx-17.0.2_windows-x64_bin-sdk.zip"
$output = "javafx-sdk.zip"

try {
    $ProgressPreference = 'SilentlyContinue'
    Invoke-WebRequest -Uri $url -OutFile $output
    
    Write-Host "Download complete! Extracting..." -ForegroundColor Green
    Expand-Archive -Path $output -DestinationPath "." -Force
    
    Write-Host "JavaFX SDK extracted successfully!" -ForegroundColor Green
    Remove-Item $output -Force
    
    Write-Host "Setup complete!" -ForegroundColor Green
}
catch {
    Write-Host "Error: $_" -ForegroundColor Red
    exit 1
}
