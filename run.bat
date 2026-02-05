@echo off
REM Car Selling System - Setup and Run Script
REM This script will set up PostgreSQL and run the application

echo.
echo ========================================
echo CarSell - Application Setup
echo ========================================
echo.

REM Check if Java is installed
echo Checking Java installation...
java -version >nul 2>nul
if %errorlevel% neq 0 (
    echo ERROR: Java is not installed or not in PATH
    echo Please install Java 25+ from https://www.oracle.com/java/technologies/downloads/
    pause
    exit /b 1
)

echo Java found!
echo.
echo IMPORTANT: Make sure PostgreSQL is running!
echo If PostgreSQL is not running:
echo   1. Open Windows Services (services.msc)
echo   2. Find "postgresql-*"
echo   3. Right-click and select "Start"
echo.
pause

echo.
echo ========================================
echo Building application...
echo ========================================
echo.

REM Build the project
call mvnw.cmd clean package -DskipTests

if %errorlevel% neq 0 (
    echo ERROR: Build failed!
    pause
    exit /b 1
)

echo.
echo ========================================
echo Build successful!
echo ========================================
echo.
echo Starting application...
REM Application will use H2 in-memory database (no PostgreSQL required)
echo Access at: http://localhost:8081
echo.
echo Press Ctrl+C to stop the server
echo.

REM Run the application
java -jar target\mobileMK-0.0.1-SNAPSHOT.jar

pause
