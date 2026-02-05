# Java Installation Checker and Setup Helper
Write-Host ""
Write-Host "========================================"
Write-Host "Java Setup Checker for mobileMK"
Write-Host "========================================"
Write-Host ""

# Check if Java is in PATH
$javaInPath = Get-Command java -ErrorAction SilentlyContinue

if ($javaInPath) {
    Write-Host "✅ Java found in PATH!" -ForegroundColor Green
    Write-Host ""
    Write-Host "Java version:"
    java -version
    Write-Host ""
    Write-Host "You can now run the application with:"
    Write-Host "  .\mvnw.cmd spring-boot:run" -ForegroundColor Cyan
    Write-Host ""
    exit 0
}

Write-Host "❌ Java not found in PATH" -ForegroundColor Red
Write-Host ""

# Check common Java installation locations
Write-Host "Searching for Java in common locations..." -ForegroundColor Yellow
Write-Host ""

$javaLocations = @(
    "C:\Program Files\Java",
    "C:\Program Files (x86)\Java",
    "C:\Program Files\Eclipse Adoptium",
    "C:\Program Files\Eclipse Foundation",
    "$env:LOCALAPPDATA\Programs\Eclipse Adoptium",
    "$env:ProgramFiles\Java",
    "$env:ProgramFiles(x86)\Java"
)

$foundJava = $false

foreach ($location in $javaLocations) {
    if (Test-Path $location) {
        $javaDirs = Get-ChildItem $location -Directory -ErrorAction SilentlyContinue | Where-Object { $_.Name -like "*jdk*" -or $_.Name -like "*java*" }
        
        if ($javaDirs) {
            Write-Host "Found Java installations in: $location" -ForegroundColor Green
            foreach ($dir in $javaDirs) {
                $javaExe = Join-Path $dir.FullName "bin\java.exe"
                if (Test-Path $javaExe) {
                    Write-Host "  - $($dir.Name)" -ForegroundColor Cyan
                    Write-Host "    Path: $($dir.FullName)" -ForegroundColor Gray
                    $foundJava = $true
                    
                    # Try to get version
                    $versionOutput = & $javaExe -version 2>&1
                    Write-Host "    Version: $($versionOutput[0])" -ForegroundColor Gray
                }
            }
        }
    }
}

if ($foundJava) {
    Write-Host ""
    Write-Host "⚠️  Java is installed but not in PATH" -ForegroundColor Yellow
    Write-Host ""
    Write-Host "To add Java to PATH:" -ForegroundColor Yellow
    Write-Host "1. Copy the Java bin directory path (e.g., C:\Program Files\Java\jdk-25\bin)" -ForegroundColor White
    Write-Host "2. Add it to System Environment Variables" -ForegroundColor White
    Write-Host "3. Restart PowerShell" -ForegroundColor White
    Write-Host ""
    Write-Host "Or run the application with full path:" -ForegroundColor Yellow
    Write-Host '  $env:JAVA_HOME="C:\Program Files\Java\jdk-25"' -ForegroundColor Cyan
    Write-Host '  .\mvnw.cmd spring-boot:run' -ForegroundColor Cyan
} else {
    Write-Host "❌ No Java installation found" -ForegroundColor Red
    Write-Host ""
    Write-Host "Please install Java 25:" -ForegroundColor Yellow
    Write-Host "1. Visit: https://adoptium.net/" -ForegroundColor Cyan
    Write-Host "2. Download JDK 25 for Windows x64" -ForegroundColor Cyan
    Write-Host "3. Install and check 'Add to PATH' option" -ForegroundColor Cyan
    Write-Host "4. Restart PowerShell and run this script again" -ForegroundColor Cyan
    Write-Host ""
    Write-Host "Alternative: Use IntelliJ IDEA to run the project" -ForegroundColor Yellow
    Write-Host "  - Open MobileMkApplication.java" -ForegroundColor White
    Write-Host "  - Right-click > Run 'MobileMkApplication.main()'" -ForegroundColor White
}

Write-Host ""
Write-Host "========================================"
Write-Host ""
