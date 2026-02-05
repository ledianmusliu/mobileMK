# 🚀 How to Run the Project

## ✅ Quick Start

### Step 1: Open PowerShell
Navigate to the project directory:
```powershell
cd "C:\Users\PULSE Electronics\IdeaProjects\mobileMK"
```

### Step 2: Run the Application
```powershell
.\mvnw.cmd spring-boot:run
```

### Step 3: Wait for Startup
The application will take 30-60 seconds to start. Look for this message:
```
Started MobileMkApplication in X.XXX seconds
```

### Step 4: Open Your Browser
Go to: **http://localhost:8081**

---

## 🎯 Alternative Ways to Run

### Option 1: Using the Run Script
```powershell
.\run.ps1
```

### Option 2: Using IntelliJ IDEA
1. Open `MobileMkApplication.java`
2. Right-click → **Run 'MobileMkApplication.main()'**
3. Or click the green ▶ button

### Option 3: Build JAR and Run
```powershell
# Build the project
.\mvnw.cmd clean package

# Run the JAR
java -jar target\mobileMK-0.0.1-SNAPSHOT.jar
```

---

## 🌐 Access the Application

**URL:** http://localhost:8081

**Homepage:** Shows car listings and search functionality

**Test Accounts:**
- **User:** `ledianmusliu` / `password123`
- **Admin:** `admin` / `admin123`

---

## 🛑 Stop the Application

Press **`Ctrl + C`** in the terminal where it's running

---

## ✅ Verify It's Running

### Check Status Script:
```powershell
.\check-app-status.ps1
```

### Manual Check:
```powershell
# Check if port 8081 is listening
Test-NetConnection -ComputerName localhost -Port 8081
```

### Check Java Processes:
```powershell
Get-Process | Where-Object { $_.ProcessName -like "*java*" }
```

---

## 🐛 Troubleshooting

### Problem: Port 8081 already in use
**Solution:** Change the port in `src/main/resources/application.properties`:
```properties
server.port=8082
```

### Problem: Application won't start
**Check:**
1. Java is installed: `java -version`
2. JAVA_HOME is set: `echo $env:JAVA_HOME`
3. Maven dependencies downloaded (first run takes longer)

### Problem: "JAVA_HOME not set"
**Solution:** See `SETUP_JAVA_HOME_STEP_BY_STEP.md`

### Problem: Build errors
**Solution:**
```powershell
# Clean and rebuild
.\mvnw.cmd clean install
```

---

## 📊 Application Features

Once running, you can:
- ✅ Browse car listings
- ✅ Register/Login
- ✅ Post car listings (after login)
- ✅ Search and filter cars
- ✅ Admin dashboard (admin account)
- ✅ Manage your car listings

---

## 💡 Pro Tips

1. **First Run:** May take 1-2 minutes (downloading dependencies)
2. **Subsequent Runs:** Usually 30-60 seconds
3. **Hot Reload:** Changes to Java files require restart
4. **Database:** Uses H2 in-memory (data resets on restart)
5. **H2 Console:** http://localhost:8081/h2-console
   - JDBC URL: `jdbc:h2:mem:cardb`
   - Username: `sa`
   - Password: (empty)

---

## 🎉 You're All Set!

The application is now running. Open http://localhost:8081 in your browser and start exploring! 🚗✨
