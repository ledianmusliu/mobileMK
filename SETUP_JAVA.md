# Java Setup Guide for mobileMK Project

## ⚠️ Java Not Found

Java is required to run this Spring Boot application. The project requires **Java 25** (or compatible version).

## 🚀 Quick Setup Options

### Option 1: Install Java 25 (Recommended)

1. **Download Java 25:**
   - Visit: https://jdk.java.net/25/ (Oracle JDK)
   - Or: https://adoptium.net/ (Eclipse Temurin - OpenJDK)
   - Download the Windows x64 installer

2. **Install Java:**
   - Run the installer
   - **IMPORTANT:** Check "Add to PATH" during installation
   - Or manually add Java to PATH after installation

3. **Verify Installation:**
   ```powershell
   java -version
   ```
   Should show: `openjdk version "25"` or similar

4. **Run the Project:**
   ```powershell
   .\mvnw.cmd spring-boot:run
   ```

### Option 2: Use IntelliJ IDEA (Easiest)

Since you're using IntelliJ IDEA:

1. **Open the project in IntelliJ IDEA**
2. **IntelliJ will automatically detect and use its bundled JDK**
3. **Right-click on `MobileMkApplication.java`**
4. **Select "Run 'MobileMkApplication.main()'"**
5. **Or use the green play button next to the main method**

The application will start at: **http://localhost:8081**

### Option 3: Manual Java Installation

If Java is installed but not in PATH:

1. **Find Java installation:**
   - Common locations:
     - `C:\Program Files\Java\jdk-25`
     - `C:\Program Files\Eclipse Adoptium\jdk-25`
     - `C:\Users\[YourName]\AppData\Local\Programs\Eclipse Adoptium`

2. **Add to PATH:**
   ```powershell
   # Run as Administrator
   [Environment]::SetEnvironmentVariable("Path", $env:Path + ";C:\Program Files\Java\jdk-25\bin", "Machine")
   ```

3. **Restart PowerShell/Command Prompt**

## 📝 After Java is Installed

Once Java is available, run:

```powershell
# Navigate to project directory
cd "C:\Users\PULSE Electronics\IdeaProjects\mobileMK"

# Run the application
.\mvnw.cmd spring-boot:run
```

Or use the provided script:
```powershell
.\run.ps1
```

## ✅ Verify Everything Works

1. **Check Java:**
   ```powershell
   java -version
   ```

2. **Check Maven Wrapper:**
   ```powershell
   .\mvnw.cmd --version
   ```

3. **Run Application:**
   ```powershell
   .\mvnw.cmd spring-boot:run
   ```

4. **Access Application:**
   - Open browser: http://localhost:8081
   - You should see the Car Selling System homepage

## 🎯 Default Test Accounts

After the application starts, you can use:

**Regular User:**
- Username: `ledianmusliu`
- Password: `password123`

**Admin User:**
- Username: `admin`
- Password: `admin123`

## 💡 Notes

- The project uses **H2 in-memory database** (no PostgreSQL needed for development)
- Application runs on **port 8081**
- H2 Console available at: http://localhost:8081/h2-console
  - JDBC URL: `jdbc:h2:mem:cardb`
  - Username: `sa`
  - Password: (empty)

## 🆘 Troubleshooting

**"Java not found" error:**
- Ensure Java is installed and in PATH
- Restart terminal after adding Java to PATH

**"Port 8081 already in use":**
- Change port in `src/main/resources/application.properties`
- Set: `server.port=8082`

**Build errors:**
- Ensure internet connection (Maven downloads dependencies)
- Try: `.\mvnw.cmd clean install`
