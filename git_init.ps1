$gitPath = "D:\programs\Git\bin\git.exe"

Write-Host "Initializing Git repository..." -ForegroundColor Cyan

# Initialize
& $gitPath init

# Add files
Write-Host "Adding files..." -ForegroundColor Cyan
& $gitPath add .

# Commit
Write-Host "Creating initial commit..." -ForegroundColor Cyan
& $gitPath commit -m "Initial commit: Smart Resume Screening System"

# Show status
Write-Host "`nRepository created successfully!" -ForegroundColor Green
Write-Host "`nCurrent status:" -ForegroundColor Yellow
& $gitPath status

Write-Host "`n========================================" -ForegroundColor Cyan
Write-Host "Next Steps:" -ForegroundColor Cyan
Write-Host "========================================" -ForegroundColor Cyan
Write-Host "1. Create a new repository on GitHub"
Write-Host "2. Run these commands:"
Write-Host ""
Write-Host "   D:\programs\Git\bin\git.exe remote add origin YOUR_GITHUB_URL" -ForegroundColor Yellow
Write-Host "   D:\programs\Git\bin\git.exe branch -M main" -ForegroundColor Yellow
Write-Host "   D:\programs\Git\bin\git.exe push -u origin main" -ForegroundColor Yellow
Write-Host ""
