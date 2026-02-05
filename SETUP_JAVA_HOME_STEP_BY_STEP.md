# 🔧 Step-by-Step Guide: Setting JAVA_HOME on Windows

## 📋 Prerequisites
- Java is installed at: `C:\Program Files\Java\jdk-25.0.2`
- You have Administrator privileges

---

## 🎯 Method 1: Using Windows GUI (Easiest - Recommended)

### Step 1: Open System Properties
1. Press **`Win + X`** (Windows key + X)
2. Click **"System"** from the menu
   - OR right-click **"This PC"** → **"Properties"**

### Step 2: Access Environment Variables
1. In the System window, click **"Advanced system settings"** (on the left side)
2. A new window "System Properties" will open
3. Click the **"Environment Variables..."** button (at the bottom)

### Step 3: Create JAVA_HOME Variable
1. In the "Environment Variables" window, you'll see two sections:
   - **User variables** (top section - for your user only)
   - **System variables** (bottom section - for all users) ⭐ **Use this one**

2. In the **"System variables"** section, click **"New..."**

3. Fill in the form:
   - **Variable name:** `JAVA_HOME`
   - **Variable value:** `C:\Program Files\Java\jdk-25.0.2`
   - Click **"OK"**

### Step 4: Add Java to PATH
1. Still in the **"System variables"** section, find the variable named **"Path"**
2. Click on **"Path"** to select it
3. Click **"Edit..."**

4. In the "Edit environment variable" window:
   - Click **"New"** button
   - Type: `C:\Program Files\Java\jdk-25.0.2\bin`
   - Click **"OK"**

5. Click **"OK"** on all remaining windows to save

### Step 5: Verify the Changes
1. **Close all PowerShell/Command Prompt windows** (important!)
2. Open a **new PowerShell** window
3. Run these commands to verify:

```powershell
echo $env:JAVA_HOME
java -version
```

You should see:
- `JAVA_HOME` showing: `C:\Program Files\Java\jdk-25.0.2`
- `java -version` showing Java 25.0.2

---

## 🎯 Method 2: Using PowerShell (Fast - Requires Admin)

### Step 1: Open PowerShell as Administrator
1. Press **`Win + X`**
2. Click **"Windows PowerShell (Admin)"** or **"Terminal (Admin)"**
3. Click **"Yes"** when prompted by User Account Control

### Step 2: Set JAVA_HOME
Copy and paste this command (press Enter):

```powershell
[Environment]::SetEnvironmentVariable("JAVA_HOME", "C:\Program Files\Java\jdk-25.0.2", "Machine")
```

You should see no error message if successful.

### Step 3: Add Java to PATH
Copy and paste these commands one by one:

```powershell
$currentPath = [Environment]::GetEnvironmentVariable("Path", "Machine")
```

```powershell
$javaBinPath = "C:\Program Files\Java\jdk-25.0.2\bin"
```

```powershell
if ($currentPath -notlike "*$javaBinPath*") {
    [Environment]::SetEnvironmentVariable("Path", "$currentPath;$javaBinPath", "Machine")
    Write-Host "Java added to PATH successfully!" -ForegroundColor Green
} else {
    Write-Host "Java is already in PATH" -ForegroundColor Yellow
}
```

### Step 4: Verify the Changes
1. **Close the PowerShell window**
2. Open a **new PowerShell** window (doesn't need to be admin)
3. Run:

```powershell
echo $env:JAVA_HOME
java -version
```

---

## 🎯 Method 3: Using Command Prompt (CMD) as Admin

### Step 1: Open CMD as Administrator
1. Press **`Win + X`**
2. Click **"Command Prompt (Admin)"** or **"Terminal (Admin)"**
3. Click **"Yes"** when prompted

### Step 2: Set JAVA_HOME
Run this command:

```cmd
setx JAVA_HOME "C:\Program Files\Java\jdk-25.0.2" /M
```

### Step 3: Add Java to PATH
Run this command:

```cmd
setx Path "%Path%;C:\Program Files\Java\jdk-25.0.2\bin" /M
```

### Step 4: Verify
1. Close CMD
2. Open a new CMD window
3. Run:

```cmd
echo %JAVA_HOME%
java -version
```

---

## ✅ Verification Checklist

After setting JAVA_HOME, verify everything works:

### 1. Check JAVA_HOME
```powershell
echo $env:JAVA_HOME
```
**Expected:** `C:\Program Files\Java\jdk-25.0.2`

### 2. Check Java Command
```powershell
java -version
```
**Expected:** Shows Java version 25.0.2

### 3. Check Java Compiler
```powershell
javac -version
```
**Expected:** Shows javac version 25.0.2

### 4. Check Maven
```powershell
.\mvnw.cmd --version
```
**Expected:** Shows Maven version and Java 25.0.2

---

## 🚨 Troubleshooting

### Problem: Changes not taking effect
**Solution:**
- Close ALL terminal/PowerShell windows
- Open a NEW terminal window
- Environment variables only load when a new session starts

### Problem: "Access Denied" error
**Solution:**
- Make sure you're running PowerShell/CMD as Administrator
- Right-click → "Run as Administrator"

### Problem: JAVA_HOME shows empty
**Solution:**
1. Double-check the path: `C:\Program Files\Java\jdk-25.0.2`
2. Verify Java is actually installed there:
   ```powershell
   Test-Path "C:\Program Files\Java\jdk-25.0.2\bin\java.exe"
   ```
3. If false, find your Java installation:
   ```powershell
   Get-ChildItem "C:\Program Files\Java" -Directory
   ```

### Problem: "java is not recognized"
**Solution:**
- Make sure you added `\bin` to PATH: `C:\Program Files\Java\jdk-25.0.2\bin`
- Restart your terminal after adding to PATH

---

## 📝 Quick Reference

**JAVA_HOME value:**
```
C:\Program Files\Java\jdk-25.0.2
```

**PATH addition:**
```
C:\Program Files\Java\jdk-25.0.2\bin
```

**Verify commands:**
```powershell
echo $env:JAVA_HOME
java -version
javac -version
```

---

## 🎉 After Setup

Once JAVA_HOME is set permanently, you can:

1. **Run your Spring Boot app anytime:**
   ```powershell
   cd "C:\Users\PULSE Electronics\IdeaProjects\mobileMK"
   .\mvnw.cmd spring-boot:run
   ```

2. **No need to set JAVA_HOME each time** - it's permanent!

3. **Works in all new terminal windows** automatically

---

## 💡 Pro Tips

- **Use System variables** (not User variables) so it works for all users
- **Always restart terminal** after changing environment variables
- **Keep the path exact** - no trailing slashes
- **JAVA_HOME** should point to the JDK folder (not the `bin` folder)
- **PATH** should include the `bin` folder inside JAVA_HOME

---

**Need help?** Check the verification section above or run:
```powershell
.\check-java.ps1
```
