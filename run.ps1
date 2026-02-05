Write-Host ""
Write-Host "========================================"
Write-Host "CarSell - Application Setup"
Write-Host "========================================"
Write-Host ""

Write-Host "Checking PostgreSQL installation..."
$psqlPath = Get-Command psql -ErrorAction SilentlyContinue

if ($null -eq $psqlPath) {
    Write-Host "ERROR: PostgreSQL is not installed or not in PATH" -ForegroundColor Red
    Write-Host "Please install PostgreSQL and add it to your system PATH" -ForegroundColor Yellow
    Write-Host "Visit: https://www.postgresql.org/download/windows/"
    Read-Host "Press Enter to exit"
    exit 1
}

Write-Host "PostgreSQL found!" -ForegroundColor Green
Write-Host ""

Write-Host "Creating database 'car_selling_db'..."
try {
    psql -U postgres -c "CREATE DATABASE car_selling_db;" 2>$null
    Write-Host "Database created successfully!" -ForegroundColor Green
} catch {
    Write-Host "Database may already exist (this is fine)" -ForegroundColor Yellow
}

Write-Host ""
Write-Host "========================================"
Write-Host "Building application..."
Write-Host "========================================"
Write-Host ""

$buildProcess = Start-Process -FilePath ".\mvnw.cmd" -ArgumentList "clean package -DskipTests" -NoNewWindow -PassThru -Wait

if ($buildProcess.ExitCode -ne 0) {
    Write-Host "ERROR: Build failed!" -ForegroundColor Red
    Read-Host "Press Enter to exit"
    exit 1
}

Write-Host ""
Write-Host "========================================"
Write-Host "Build successful!" -ForegroundColor Green
Write-Host "========================================"
Write-Host ""
Write-Host "Starting application..."
Write-Host "Access at: http://localhost:8080" -ForegroundColor Green
Write-Host ""
Write-Host "Press Ctrl+C to stop the server"
Write-Host ""

java -jar target\mobileMK-0.0.1-SNAPSHOT.jar

Read-Host "Press Enter to exit"
