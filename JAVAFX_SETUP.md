# JavaFX Setup Instructions

## Quick Setup

1. **Download JavaFX SDK 17**
   - Visit: https://gluonhq.com/products/javafx/
   - Download: JavaFX Windows SDK 17.0.2 (or latest 17.x)
   - Direct link: https://download2.gluonhq.com/openjfx/17.0.2/openjfx-17.0.2_windows-x64_bin-sdk.zip

2. **Extract to Project Folder**
   - Extract the downloaded ZIP file
   - You should see a folder named `javafx-sdk-17.0.2`
   - Place it in the project root directory: `e:\mini project oops\`

3. **Run the Application**
   - Double-click `run_javafx.bat`
   - OR run: `powershell -ExecutionPolicy Bypass -File setup_and_run_javafx.ps1`

## Manual Compilation (if needed)

```batch
javac --module-path javafx-sdk-17.0.2\lib --add-modules javafx.controls,javafx.fxml -d bin src\Resume.java src\ResumeScreenerApp.java

java --module-path javafx-sdk-17.0.2\lib --add-modules javafx.controls,javafx.fxml -cp bin ResumeScreenerApp
```

## Troubleshooting

- **Error: JavaFX runtime components are missing**
  - Make sure the `javafx-sdk-17.0.2` folder is in the project root
  - Check that the `lib` subfolder exists inside it

- **Compilation errors**
  - Ensure Java 11 or higher is installed: `java -version`
  - Verify JavaFX SDK path is correct
