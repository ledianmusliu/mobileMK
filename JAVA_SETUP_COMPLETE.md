# ✅ Java Setup Complete!

## Current Status

✅ Java 25.0.2 is installed at: `C:\Program Files\Java\jdk-25.0.2`  
✅ JAVA_HOME is set for this session  
✅ Application is starting...

## 🌐 Access Your Application

Once the application finishes starting (usually takes 30-60 seconds), open your browser and go to:

**http://localhost:8081**

You should see the Car Selling System homepage!

## 🔐 Test Accounts

You can use these accounts to test the application:

**Regular User:**
- Username: `ledianmusliu`
- Password: `password123`

**Admin User:**
- Username: `admin`
- Password: `admin123`

## ⚠️ Important: Make JAVA_HOME Permanent

The JAVA_HOME we set is only for this PowerShell session. To make it permanent:

### Option 1: Using PowerShell (Run as Administrator)

```powershell
# Set JAVA_HOME permanently
[Environment]::SetEnvironmentVariable("JAVA_HOME", "C:\Program Files\Java\jdk-25.0.2", "Machine")

# Add Java to PATH permanently
$currentPath = [Environment]::GetEnvironmentVariable("Path", "Machine")
$javaBinPath = "C:\Program Files\Java\jdk-25.0.2\bin"
if ($currentPath -notlike "*$javaBinPath*") {
    [Environment]::SetEnvironmentVariable("Path", "$currentPath;$javaBinPath", "Machine")
}

# Restart PowerShell after this
```

### Option 2: Using Windows GUI

1. Press `Win + X` and select "System"
2. Click "Advanced system settings"
3. Click "Environment Variables"
4. Under "System variables", click "New"
5. Variable name: `JAVA_HOME`
6. Variable value: `C:\Program Files\Java\jdk-25.0.2`
7. Click OK
8. Find "Path" in System variables, click "Edit"
9. Click "New" and add: `C:\Program Files\Java\jdk-25.0.2\bin`
10. Click OK on all dialogs
11. **Restart PowerShell/Command Prompt**

## 🚀 Running the Application Next Time

After making JAVA_HOME permanent, you can run the application anytime with:

```powershell
cd "C:\Users\PULSE Electronics\IdeaProjects\mobileMK"
.\mvnw.cmd spring-boot:run
```

Or use the provided script:
```powershell
.\run.ps1
```

## 📊 Application Details

- **Port:** 8081
- **Database:** H2 (in-memory) - No setup needed!
- **H2 Console:** http://localhost:8081/h2-console
  - JDBC URL: `jdbc:h2:mem:cardb`
  - Username: `sa`
  - Password: (leave empty)

## 🛑 Stopping the Application

To stop the running application:
- Press `Ctrl + C` in the terminal where it's running
- Or close the terminal window

## ✅ Verify Everything Works

1. **Check Java:**
   ```powershell
   java -version
   ```

2. **Check JAVA_HOME:**
   ```powershell
   echo $env:JAVA_HOME
   ```

3. **Check Application:**
   - Open: http://localhost:8081
   - You should see the homepage

## 🎉 You're All Set!

Your Spring Boot application is now running! Enjoy developing! 🚗✨
