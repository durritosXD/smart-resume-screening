@echo off
echo ====================================
echo Smart Resume Screening - Web Interface
echo ====================================
echo.

REM Try to find Java
set "JAVA_CMD=javac"
set "JAVA_RUN=java"

where javac >nul 2>&1
if %errorlevel% equ 0 goto :compile

echo Searching for Java...

if exist "C:\Program Files\Java\jdk-17\bin\javac.exe" (
    set "JAVA_CMD=C:\Program Files\Java\jdk-17\bin\javac.exe"
    set "JAVA_RUN=C:\Program Files\Java\jdk-17\bin\java.exe"
    goto :compile
)

if exist "C:\Program Files\Java\jdk-21\bin\javac.exe" (
    set "JAVA_CMD=C:\Program Files\Java\jdk-21\bin\javac.exe"
    set "JAVA_RUN=C:\Program Files\Java\jdk-21\bin\java.exe"
    goto :compile
)

echo ERROR: Java not found!
echo Please install Java JDK from:
echo https://www.oracle.com/java/technologies/downloads/
pause
exit /b 1

:compile
echo Found Java!
echo.
echo [1/2] Compiling Java files...

if not exist "bin" mkdir bin

"%JAVA_CMD%" -d bin src\*.java

if %errorlevel% neq 0 (
    echo ERROR: Compilation failed!
    pause
    exit /b 1
)

echo [2/2] Starting web server...
echo.

"%JAVA_RUN%" -cp bin WebServer
