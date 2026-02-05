# Quick Start Script - Sets JAVA_HOME and Runs the Application
Write-Host ""
Write-Host "========================================"
Write-Host "Starting mobileMK Application"
Write-Host "========================================"
Write-Host ""

# Set JAVA_HOME for this session
$javaHome = "C:\Program Files\Java\jdk-25.0.2"

if (Test-Path $javaHome) {
    $env:JAVA_HOME = $javaHome
    $env:PATH = "$javaHome\bin;$env:PATH"
    Write-Host "✅ JAVA_HOME set: $javaHome" -ForegroundColor Green
} else {
    Write-Host "❌ Java not found at: $javaHome" -ForegroundColor Red
    Write-Host ""
    Write-Host "Please set JAVA_HOME manually or install Java." -ForegroundColor Yellow
    Write-Host "See: SETUP_JAVA_HOME_STEP_BY_STEP.md" -ForegroundColor Cyan
    Read-Host "Press Enter to exit"
    exit 1
}

Write-Host ""
Write-Host "Verifying Java installation..." -ForegroundColor Yellow
java -version
Write-Host ""

Write-Host "Starting Spring Boot application..." -ForegroundColor Cyan
Write-Host "This may take 30-60 seconds on first run..." -ForegroundColor Gray
Write-Host ""
Write-Host "Once you see 'Started MobileMkApplication', open:" -ForegroundColor Yellow
Write-Host "   http://localhost:8081" -ForegroundColor Green
Write-Host ""
Write-Host "Press Ctrl+C to stop the server" -ForegroundColor Gray
Write-Host ""
Write-Host "========================================"
Write-Host ""

# Run the application
.\mvnw.cmd spring-boot:run
