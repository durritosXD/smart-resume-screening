@echo off
echo Compiling Java files...
javac -d bin src\*.java
if %errorlevel% equ 0 (
    echo Compilation successful!
) else (
    echo Compilation failed!
)
pause
