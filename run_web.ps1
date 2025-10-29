Write-Host "====================================" -ForegroundColor Cyan
Write-Host "Smart Resume Screening - Web Interface" -ForegroundColor Cyan
Write-Host "====================================" -ForegroundColor Cyan
Write-Host ""

# Function to find Java
function Find-Java {
    $javacPath = Get-Command javac -ErrorAction SilentlyContinue
    if ($javacPath) {
        return @{
            javac = "javac"
            java = "java"
        }
    }

    $javaLocations = @(
        "C:\Program Files\Java\jdk-21",
        "C:\Program Files\Java\jdk-17",
        "C:\Program Files\Java\jdk-11",
        "C:\Program Files (x86)\Java\jdk-17"
    )

    $java8Dirs = Get-ChildItem "C:\Program Files\Java" -Filter "jdk1.8.0_*" -Directory -ErrorAction SilentlyContinue
    if ($java8Dirs) {
        $javaLocations += $java8Dirs[0].FullName
    }

    foreach ($location in $javaLocations) {
        $javacExe = Join-Path $location "bin\javac.exe"
        $javaExe = Join-Path $location "bin\java.exe"
        
        if (Test-Path $javacExe) {
            Write-Host "Found Java at: $location" -ForegroundColor Green
            return @{
                javac = $javacExe
                java = $javaExe
            }
        }
    }

    return $null
}

$java = Find-Java

if (-not $java) {
    Write-Host "ERROR: Java JDK not found!" -ForegroundColor Red
    Write-Host "Please install Java JDK from:" -ForegroundColor Yellow
    Write-Host "https://www.oracle.com/java/technologies/downloads/" -ForegroundColor Yellow
    Read-Host "Press Enter to exit"
    exit 1
}

Write-Host "[1/2] Compiling Java files..." -ForegroundColor Yellow

if (-not (Test-Path "bin")) {
    New-Item -ItemType Directory -Path "bin" | Out-Null
}

& $java.javac -d bin src\*.java

if ($LASTEXITCODE -ne 0) {
    Write-Host ""
    Write-Host "ERROR: Compilation failed!" -ForegroundColor Red
    Read-Host "Press Enter to exit"
    exit 1
}

Write-Host "[2/2] Starting web server..." -ForegroundColor Green
Write-Host ""

& $java.java -cp bin WebServer
