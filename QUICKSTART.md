# 🚀 Quick Start Guide - CarSell

## Prerequisites
- Java 25 or later
- PostgreSQL 12 or later
- Maven 3.8+
- Git (optional)

---

## Step 1: Set Up PostgreSQL Database

### Using PostgreSQL CLI:
```sql
-- Connect to PostgreSQL
psql -U postgres

-- Create database
CREATE DATABASE car_selling_db;

-- Create user (if not exists)
CREATE USER postgres WITH PASSWORD 'password';

-- Grant privileges
GRANT ALL PRIVILEGES ON DATABASE car_selling_db TO postgres;

-- Verify
\l  -- List databases
```

---

## Step 2: Update Application Configuration

Edit: `src/main/resources/application.properties`

Make sure these values match your PostgreSQL setup:
```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/car_selling_db
spring.datasource.username=postgres
spring.datasource.password=password
```

**Default settings are correct if you followed Step 1 exactly.**

---

## Step 3: Build the Project

```bash
cd C:\Users\PULSE Electronics\IdeaProjects\mobileMK
mvn clean install
```

**Expected output:** BUILD SUCCESS

---

## Step 4: Run the Application

### Option A: Using Maven
```bash
mvn spring-boot:run
```

### Option B: Using Java (after building JAR)
```bash
java -jar target/mobileMK-0.0.1-SNAPSHOT.jar
```

**You should see:**
```
Started MobileMkApplication in X.XXX seconds
```

---

## Step 5: Access the Application

Open your browser and navigate to:
```
http://localhost:8080
```

You should see the CarSell homepage! 🎉

---

## First Time Usage

### 1. **Register a New Account**
- Click **Register** on the homepage
- Fill in: Username, Email, Password
- Click **Create Account**

### 2. **Login**
- Click **Login** on the homepage
- Enter your username and password
- Click **Login**

### 3. **Post Your First Car**
- Click **Post Car** (or navigate to `/car/add`)
- Fill in car details:
  - Brand: `Toyota`
  - Model: `Camry`
  - Year: `2020`
  - Price: `25000`
  - Mileage: `50000`
  - Fuel Type: `Petrol`
  - Transmission: `Automatic`
  - Description: `Great car, well maintained...` (at least 10 characters)
- Click **Post Car**

### 4. **Search & Browse Cars**
- Go to **Browse Cars** or search from home
- Try filters:
  - Search by brand
  - Filter by price range
  - Filter by year
  - Use keyword search

### 5. **View Car Details**
- Click **View Details** on any car card
- See full car information
- Contact seller (feature ready)

### 6. **Manage Your Listings**
- Click **My Cars**
- See all your posted cars
- **Edit** to update listing
- **Delete** to remove listing

---

## Admin Features

### Creating an Admin User

You need to manually set a user as admin in the database:

```sql
-- Connect to database
psql -U postgres car_selling_db

-- Update user role to admin
UPDATE users SET role = 'ADMIN' WHERE username = 'your_username';

-- Verify
SELECT username, role FROM users;
```

### Access Admin Panel
- After logging in as admin, you'll see **Admin Panel** in navbar
- Click to access dashboard

### Admin Actions
1. **Manage Users**
   - View all users
   - Enable/disable users
   - Make user an admin
   - Remove admin privileges
   - Delete users

2. **Manage Cars**
   - View all car listings
   - Delete any car listing

3. **View Statistics**
   - Total users
   - Total admins
   - Total cars

---

## Test Accounts

After initial setup, you can create your own accounts. Or manually create test users:

```sql
-- Hash password 'password123' using BCrypt
-- You can use online tools or this command:
-- echo -n 'password123' | openssl dgst -sha256

INSERT INTO users (username, email, password, role, enabled, created_at)
VALUES (
  'demo_user',
  'demo@test.com',
  '$2a$10$slYQmyNdGzin7olVN3p5Be7DFH0KLQdqq1FeVe/E0J2ILxW3BUP4m', -- bcrypt('password123')
  'USER',
  true,
  NOW()
);
```

---

## Common Issues & Solutions

### Issue: Database Connection Failed
**Error:** `org.postgresql.util.PSQLException`

**Solution:**
1. Verify PostgreSQL is running
2. Check database credentials in `application.properties`
3. Verify database exists: `psql -U postgres -l`
4. Restart PostgreSQL service

### Issue: Port 8080 Already In Use
**Error:** `Address already in use: JVM_Bind`

**Solution:**
Change the port in `application.properties`:
```properties
server.port=8081
```

Then access: `http://localhost:8081`

### Issue: Table Doesn't Exist
**Error:** `ERROR: relation "users" does not exist`

**Solution:**
This happens when Spring creates tables. Ensure `application.properties` has:
```properties
spring.jpa.hibernate.ddl-auto=create-drop
```

Tables will be created automatically on first run.

### Issue: Login Always Fails
**Error:** Invalid username or password

**Solution:**
1. Verify you registered correctly
2. Check username is correct (case-sensitive)
3. Check user is enabled in database:
   ```sql
   SELECT * FROM users WHERE username = 'your_username';
   ```

---

## Useful URLs

| Page | URL |
|------|-----|
| Home | `http://localhost:8080/` |
| Register | `http://localhost:8080/register` |
| Login | `http://localhost:8080/login` |
| Browse Cars | `http://localhost:8080/car` |
| Add Car | `http://localhost:8080/car/add` |
| My Cars | `http://localhost:8080/my-cars` |
| Admin Dashboard | `http://localhost:8080/admin/dashboard` |
| Manage Users | `http://localhost:8080/admin/users` |
| Manage Cars | `http://localhost:8080/admin/cars` |

## REST API Examples

Test the REST API using Postman, curl, or any HTTP client:

```bash
# Get all cars
curl http://localhost:8080/api/cars

# Get car by ID
curl http://localhost:8080/api/cars/1

# Search by brand
curl "http://localhost:8080/api/cars/search/brand?brand=Toyota&page=0&size=10"

# Search by keyword
curl "http://localhost:8080/api/cars/search/keyword?keyword=Camry&page=0&size=10"

# Search by price range
curl "http://localhost:8080/api/cars/search/price?minPrice=20000&maxPrice=30000&page=0&size=10"
```

---

## Folder Structure Quick Reference

```
mobileMK/
├── src/main/java/examples/mobilemk/
│   ├── controller/      ← Web request handlers
│   ├── service/         ← Business logic
│   ├── repository/      ← Database access
│   ├── entity/          ← JPA entities
│   ├── dto/             ← Data transfer objects
│   ├── mapper/          ← Entity ↔ DTO converters
│   ├── security/        ← Security configuration
│   ├── config/          ← Application config
│   └── exception/       ← Error handling
├── src/main/resources/
│   ├── templates/       ← HTML pages
│   ├── static/
│   │   ├── css/         ← Stylesheets
│   │   └── js/          ← JavaScript
│   └── application.properties  ← Configuration
└── pom.xml              ← Maven dependencies
```

---

## What's Next?

After getting comfortable with the app:

1. **Explore the Code**
   - Read `README.md` for detailed documentation
   - Check `IMPLEMENTATION_SUMMARY.md` for architecture details

2. **Customize**
   - Modify styling in `static/css/custom.css`
   - Add features in service layer
   - Create new REST endpoints

3. **Deploy**
   - Package as JAR for production
   - Use Docker for containerization
   - Deploy to cloud (AWS, Azure, Heroku, etc.)

4. **Enhance**
   - Add image upload functionality
   - Implement email notifications
   - Add user messaging system
   - Create car comparison feature

---

## Getting Help

### Check Logs
The application logs will show any errors. Look for messages like:
- `ERROR` - Something went wrong
- `WARN` - Warning about something
- `INFO` - General information

### Database Debugging
```sql
-- Check tables created
\dt

-- View users
SELECT * FROM users;

-- View cars
SELECT * FROM cars;

-- View car images
SELECT * FROM car_images;
```

### Browser Console
- Open browser DevTools (F12)
- Check Console tab for JavaScript errors
- Check Network tab for API calls

---

## Quick Commands Reference

```bash
# Build project
mvn clean install

# Run application
mvn spring-boot:run

# Build JAR
mvn package

# Run JAR
java -jar target/mobileMK-0.0.1-SNAPSHOT.jar

# Skip tests (faster build)
mvn clean install -DskipTests

# View dependencies
mvn dependency:tree
```

---

## Success Checklist

- [ ] PostgreSQL is installed and running
- [ ] Database `car_selling_db` is created
- [ ] Application builds without errors
- [ ] Application starts without errors
- [ ] Can access homepage at `http://localhost:8080`
- [ ] Can register a new account
- [ ] Can login with registered account
- [ ] Can post a car listing
- [ ] Can view car listings
- [ ] Can search and filter cars
- [ ] Can edit and delete own listings

---

**🎉 You're all set! Enjoy using CarSell! 🚗**

For more detailed information, see `README.md`
