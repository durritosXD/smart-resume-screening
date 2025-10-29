@echo off
echo ====================================
echo Smart Resume Screening System
echo ====================================
echo.

REM Try to find Java installation
set "JAVA_CMD=javac"
set "JAVA_RUN=java"

REM Check if javac is in PATH
where javac >nul 2>&1
if %errorlevel% equ 0 goto :compile

REM Try common Java installation paths
echo Java not found in PATH. Searching common locations...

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

if exist "C:\Program Files\Java\jdk-11\bin\javac.exe" (
    set "JAVA_CMD=C:\Program Files\Java\jdk-11\bin\javac.exe"
    set "JAVA_RUN=C:\Program Files\Java\jdk-11\bin\java.exe"
    goto :compile
)

if exist "C:\Program Files\Java\jdk1.8.0_*\bin\javac.exe" (
    for /d %%i in ("C:\Program Files\Java\jdk1.8.0_*") do (
        set "JAVA_CMD=%%i\bin\javac.exe"
        set "JAVA_RUN=%%i\bin\java.exe"
    )
    goto :compile
)

REM Check Program Files (x86)
if exist "C:\Program Files (x86)\Java\jdk-17\bin\javac.exe" (
    set "JAVA_CMD=C:\Program Files (x86)\Java\jdk-17\bin\javac.exe"
    set "JAVA_RUN=C:\Program Files (x86)\Java\jdk-17\bin\java.exe"
    goto :compile
)

echo.
echo ERROR: Java JDK not found!
echo.
echo Please install Java JDK from:
echo https://www.oracle.com/java/technologies/downloads/
echo.
echo After installation, restart your computer.
pause
exit /b 1

:compile
echo Found Java at: %JAVA_CMD%
echo.
echo [1/2] Compiling Java files...

if not exist "bin" mkdir bin

"%JAVA_CMD%" -d bin src\*.java

if %errorlevel% neq 0 (
    echo.
    echo ERROR: Compilation failed!
    echo Please check the error messages above.
    pause
    exit /b 1
)

echo [2/2] Compilation successful!
echo.
echo Running Resume Screener...
echo.
"%JAVA_RUN%" -cp bin ResumeScreener
echo.
echo ====================================
pause
