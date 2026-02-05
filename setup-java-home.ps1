# Automated JAVA_HOME Setup Script
# Run this script as Administrator

Write-Host ""
Write-Host "========================================"
Write-Host "JAVA_HOME Setup Script"
Write-Host "========================================"
Write-Host ""

# Check if running as Administrator
$isAdmin = ([Security.Principal.WindowsPrincipal] [Security.Principal.WindowsIdentity]::GetCurrent()).IsInRole([Security.Principal.WindowsBuiltInRole]::Administrator)

if (-not $isAdmin) {
    Write-Host "❌ This script requires Administrator privileges!" -ForegroundColor Red
    Write-Host ""
    Write-Host "Please:" -ForegroundColor Yellow
    Write-Host "1. Right-click PowerShell" -ForegroundColor White
    Write-Host "2. Select 'Run as Administrator'" -ForegroundColor White
    Write-Host "3. Run this script again" -ForegroundColor White
    Write-Host ""
    Write-Host "Or use Method 1 (GUI) from SETUP_JAVA_HOME_STEP_BY_STEP.md" -ForegroundColor Cyan
    Write-Host ""
    Read-Host "Press Enter to exit"
    exit 1
}

Write-Host "✅ Running as Administrator" -ForegroundColor Green
Write-Host ""

# Find Java installation
Write-Host "Searching for Java installation..." -ForegroundColor Yellow
$javaPath = "C:\Program Files\Java\jdk-25.0.2"

if (-not (Test-Path $javaPath)) {
    Write-Host "⚠️  Java not found at expected location: $javaPath" -ForegroundColor Yellow
    Write-Host ""
    Write-Host "Searching in common locations..." -ForegroundColor Yellow
    
    $searchPaths = @(
        "C:\Program Files\Java",
        "C:\Program Files (x86)\Java",
        "C:\Program Files\Eclipse Adoptium"
    )
    
    $foundJava = $false
    foreach ($searchPath in $searchPaths) {
        if (Test-Path $searchPath) {
            $javaDirs = Get-ChildItem $searchPath -Directory -ErrorAction SilentlyContinue | Where-Object { 
                $_.Name -like "*jdk*" -or $_.Name -like "*java*" 
            } | Sort-Object Name -Descending
            
            if ($javaDirs) {
                $latestJava = $javaDirs[0]
                $javaPath = $latestJava.FullName
                Write-Host "✅ Found Java at: $javaPath" -ForegroundColor Green
                $foundJava = $true
                break
            }
        }
    }
    
    if (-not $foundJava) {
        Write-Host "❌ Java installation not found!" -ForegroundColor Red
        Write-Host ""
        Write-Host "Please install Java first, or use Method 1 (GUI) to set JAVA_HOME manually." -ForegroundColor Yellow
        Write-Host "See: SETUP_JAVA_HOME_STEP_BY_STEP.md" -ForegroundColor Cyan
        Write-Host ""
        Read-Host "Press Enter to exit"
        exit 1
    }
}

# Verify Java installation
$javaExe = Join-Path $javaPath "bin\java.exe"
if (-not (Test-Path $javaExe)) {
    Write-Host "❌ Java executable not found at: $javaExe" -ForegroundColor Red
    Write-Host "Please verify Java installation." -ForegroundColor Yellow
    Read-Host "Press Enter to exit"
    exit 1
}

Write-Host "✅ Java installation verified: $javaPath" -ForegroundColor Green
Write-Host ""

# Get Java version
try {
    $javaVersion = & $javaExe -version 2>&1 | Select-Object -First 1
    Write-Host "Java Version: $javaVersion" -ForegroundColor Cyan
    Write-Host ""
} catch {
    Write-Host "⚠️  Could not get Java version" -ForegroundColor Yellow
}

# Set JAVA_HOME
Write-Host "Setting JAVA_HOME..." -ForegroundColor Yellow
try {
    [Environment]::SetEnvironmentVariable("JAVA_HOME", $javaPath, "Machine")
    Write-Host "✅ JAVA_HOME set to: $javaPath" -ForegroundColor Green
} catch {
    Write-Host "❌ Failed to set JAVA_HOME: $_" -ForegroundColor Red
    Read-Host "Press Enter to exit"
    exit 1
}

# Add Java to PATH
Write-Host ""
Write-Host "Adding Java to PATH..." -ForegroundColor Yellow
$javaBinPath = Join-Path $javaPath "bin"
$currentPath = [Environment]::GetEnvironmentVariable("Path", "Machine")

if ($currentPath -like "*$javaBinPath*") {
    Write-Host "ℹ️  Java is already in PATH" -ForegroundColor Cyan
} else {
    try {
        $newPath = "$currentPath;$javaBinPath"
        [Environment]::SetEnvironmentVariable("Path", $newPath, "Machine")
        Write-Host "✅ Java added to PATH: $javaBinPath" -ForegroundColor Green
    } catch {
        Write-Host "❌ Failed to add Java to PATH: $_" -ForegroundColor Red
        Write-Host ""
        Write-Host "You can add it manually using Method 1 (GUI)" -ForegroundColor Yellow
        Read-Host "Press Enter to exit"
        exit 1
    }
}

Write-Host ""
Write-Host "========================================"
Write-Host "✅ Setup Complete!" -ForegroundColor Green
Write-Host "========================================"
Write-Host ""
Write-Host "⚠️  IMPORTANT: Close and reopen all terminal windows for changes to take effect!" -ForegroundColor Yellow
Write-Host ""
Write-Host "After reopening PowerShell, verify with:" -ForegroundColor Cyan
Write-Host "  echo `$env:JAVA_HOME" -ForegroundColor White
Write-Host "  java -version" -ForegroundColor White
Write-Host ""
Write-Host "Then you can run your Spring Boot app:" -ForegroundColor Cyan
Write-Host "  .\mvnw.cmd spring-boot:run" -ForegroundColor White
Write-Host ""
Read-Host "Press Enter to exit"
