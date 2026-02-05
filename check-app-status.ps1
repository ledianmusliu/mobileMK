# Application Status Checker
Write-Host ""
Write-Host "========================================"
Write-Host "Checking Application Status"
Write-Host "========================================"
Write-Host ""

# Check if port 8081 is in use
$portCheck = Test-NetConnection -ComputerName localhost -Port 8081 -InformationLevel Quiet -WarningAction SilentlyContinue

if ($portCheck) {
    Write-Host "✅ Application is RUNNING!" -ForegroundColor Green
    Write-Host ""
    Write-Host "🌐 Open your browser and go to:" -ForegroundColor Cyan
    Write-Host "   http://localhost:8081" -ForegroundColor Yellow
    Write-Host ""
} else {
    Write-Host "⏳ Application is starting or not running yet..." -ForegroundColor Yellow
    Write-Host ""
    Write-Host "The application may take 30-60 seconds to start." -ForegroundColor Gray
    Write-Host "Check the terminal where you ran 'mvnw.cmd spring-boot:run' for startup logs." -ForegroundColor Gray
    Write-Host ""
    Write-Host "If you see errors, make sure:" -ForegroundColor Yellow
    Write-Host "  1. JAVA_HOME is set correctly" -ForegroundColor White
    Write-Host "  2. Port 8081 is not already in use" -ForegroundColor White
    Write-Host "  3. All Maven dependencies are downloaded" -ForegroundColor White
    Write-Host ""
}

# Check Java processes
Write-Host "Java processes running:" -ForegroundColor Cyan
Get-Process | Where-Object { $_.ProcessName -like "*java*" } | Select-Object ProcessName, Id, CPU | Format-Table

Write-Host ""
Write-Host "========================================"
Write-Host ""
