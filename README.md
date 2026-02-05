# 🚗 CarSell - Car Selling System

A modern, full-featured Spring Boot application for buying and selling cars online. Users can register, login, post car listings, search and browse cars, while admins manage users and listings.

## 📋 Project Overview

CarSell is a complete car selling platform with:
- **User Authentication & Registration** - Secure login/registration with BCrypt password encryption
- **Role-Based Access Control** - Separate USER and ADMIN roles with different permissions
- **Car Listings Management** - Users can create, edit, and delete their car listings
- **Advanced Search & Filtering** - Search by brand, price range, year, fuel type, and keywords
- **Pagination & Sorting** - Browse cars with paginated results (10 per page)
- **Admin Dashboard** - Manage users and car listings
- **REST API** - Full REST API endpoints for car operations
- **Responsive Design** - Modern Bootstrap 5 UI with mobile support

---

## 🛠️ Tech Stack

### Backend
- **Spring Boot 4.0.2** - Web framework
- **Spring Security 6** - Authentication & authorization
- **Spring Data JPA (Hibernate)** - ORM & database
- **PostgreSQL** - Relational database
- **Lombok** - Reduce boilerplate code
- **Jakarta Validation** - Input validation

### Frontend
- **Thymeleaf** - Server-side templating
- **Bootstrap 5.3** - Responsive UI framework
- **JavaScript** - Client-side interactivity
- **HTML5 & CSS3** - Markup & styling

### Tools & Dependencies
- **Maven** - Build and dependency management
- **Git** - Version control

---

## 📁 Project Structure

```
mobileMK/
├── src/main/java/examples/mobilemk/
│   ├── entity/                    # JPA Entities
│   │   ├── User.java
│   │   ├── Car.java
│   │   ├── CarImage.java
│   │   └── UserRole.java
│   ├── dto/                       # Data Transfer Objects
│   │   ├── RegisterRequest.java
│   │   ├── UserDto.java
│   │   └── CarDto.java
│   ├── mapper/                    # Entity <-> DTO Mappers
│   │   ├── UserMapper.java
│   │   └── CarMapper.java
│   ├── repository/                # JPA Repositories
│   │   ├── UserRepository.java
│   │   ├── CarRepository.java
│   │   └── CarImageRepository.java
│   ├── service/                   # Business Logic
│   │   ├── UserService.java
│   │   └── CarService.java
│   ├── controller/                # Request Handlers
│   │   ├── AuthController.java
│   │   ├── HomeController.java
│   │   ├── CarController.java
│   │   ├── CarRestController.java
│   │   └── AdminController.java
│   ├── security/                  # Security Config
│   │   └── CustomUserDetailsService.java
│   ├── config/                    # Application Config
│   │   └── SecurityConfig.java
│   └── MobileMkApplication.java   # Main entry point
├── src/main/resources/
│   ├── application.properties     # Configuration
│   ├── templates/                 # Thymeleaf templates
│   │   ├── index.html
│   │   ├── login.html
│   │   ├── register.html
│   │   ├── car-list.html
│   │   ├── car-details.html
│   │   ├── add-car.html
│   │   ├── edit-car.html
│   │   ├── my-cars.html
│   │   ├── search-results.html
│   │   ├── admin-dashboard.html
│   │   ├── admin-users.html
│   │   ├── admin-cars.html
│   │   └── access-denied.html
│   └── static/
│       ├── css/custom.css
│       └── js/app.js
└── pom.xml                        # Maven configuration
```

---

## 👥 User Roles & Permissions

### 👤 USER Role
- ✅ Register & Login
- ✅ Create car listings
- ✅ View own car listings
- ✅ Edit own listings
- ✅ Delete own listings
- ✅ Browse all cars
- ✅ Search & filter cars
- ✅ View car details
- ✅ Contact seller (feature ready)

### 🛡️ ADMIN Role
- ✅ All user permissions
- ✅ View all users (paginated)
- ✅ Enable/disable users
- ✅ Make user an admin
- ✅ Remove admin privileges
- ✅ Delete users
- ✅ View all car listings
- ✅ Delete any car listing
- ✅ Access admin dashboard

---

## 🗄️ Database Schema

### Users Table
```sql
users:
  - id (BIGINT, PK)
  - username (VARCHAR, UNIQUE)
  - email (VARCHAR, UNIQUE)
  - password (VARCHAR, encrypted)
  - role (ENUM: USER, ADMIN)
  - enabled (BOOLEAN)
  - created_at (TIMESTAMP)
```

### Cars Table
```sql
cars:
  - id (BIGINT, PK)
  - brand (VARCHAR)
  - model (VARCHAR)
  - year (INTEGER, 1990-2025)
  - price (DECIMAL, > 0)
  - mileage (INTEGER, >= 0)
  - fuel_type (VARCHAR)
  - transmission (VARCHAR)
  - description (TEXT, 10-1000 chars)
  - owner_id (BIGINT, FK → users)
  - created_at (TIMESTAMP)
```

### Car Images Table
```sql
car_images:
  - id (BIGINT, PK)
  - image_url (TEXT)
  - car_id (BIGINT, FK → cars)
```

### Relationships
- `User` → `Car`: **One-to-Many** (one user can have many cars)
- `Car` → `CarImage`: **One-to-Many** (one car can have many images)

---

## 🚀 Getting Started

### Prerequisites
- Java 25+
- PostgreSQL 12+
- Maven 3.8+

### Installation

1. **Clone the repository**
```bash
git clone <repository-url>
cd mobileMK
```

2. **Configure PostgreSQL**
Create a database and user:
```sql
CREATE DATABASE car_selling_db;
CREATE USER postgres WITH PASSWORD 'password';
GRANT ALL PRIVILEGES ON DATABASE car_selling_db TO postgres;
```

3. **Update application.properties**
Edit `src/main/resources/application.properties`:
```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/car_selling_db
spring.datasource.username=postgres
spring.datasource.password=password
```

4. **Build the project**
```bash
mvn clean install
```

5. **Run the application**
```bash
mvn spring-boot:run
```

The application will start at: **http://localhost:8080**

---

## 📚 API Endpoints

### Authentication
```
POST   /register              - Register new user
POST   /login                 - Login with credentials
POST   /logout                - Logout current user
```

### Car Operations (REST)
```
GET    /api/cars              - Get all cars (paginated)
GET    /api/cars/{id}         - Get car by ID
GET    /api/cars/search/brand - Search by brand
GET    /api/cars/search/keyword - Search by keyword
GET    /api/cars/search/price - Search by price range
GET    /api/cars/search/year  - Search by year
GET    /api/cars/search/fueltype - Search by fuel type
```

### Car Management (Web)
```
GET    /car                   - Browse all cars
GET    /car/{id}              - View car details
GET    /car/add               - Car posting form
POST   /car/add               - Create new car
GET    /car/edit/{id}         - Edit car form
POST   /car/edit/{id}         - Update car
POST   /car/delete/{id}       - Delete car
GET    /my-cars               - My car listings
```

### Admin Operations
```
GET    /admin/dashboard       - Admin dashboard
GET    /admin/users           - Manage users
GET    /admin/users/admins    - Manage admins
POST   /admin/users/{id}/toggle-status - Enable/disable user
POST   /admin/users/{id}/make-admin - Promote to admin
POST   /admin/users/{id}/make-user - Demote to user
POST   /admin/users/{id}/delete - Delete user
GET    /admin/cars            - Manage cars
POST   /admin/cars/{id}/delete - Delete car
```

---

## ✨ Key Features

### 🔐 Security
- BCryptPasswordEncoder for password hashing
- Spring Security role-based access control
- CSRF protection enabled
- Session-based authentication

### 🔍 Search & Filter
- Search by brand (case-insensitive)
- Filter by price range
- Filter by year range
- Filter by fuel type
- Full-text keyword search
- Combined filtering with multiple criteria

### 📄 Pagination
- 10 cars per page
- First, Previous, Next, Last navigation
- Current page indicator
- Total pages display

### 💾 Input Validation
- Username: 4-50 characters
- Email: Valid email format
- Password: Minimum 6 characters
- Car price: Must be > 0
- Car year: 1990-2025
- Car description: 10-1000 characters
- Mileage: Cannot be negative

### 🎨 UI/UX
- Responsive Bootstrap 5 design
- Mobile-friendly interface
- Smooth animations & transitions
- Clear error messages
- Success notifications
- Empty states

---

## 📸 Screenshots

### Home Page
- Featured cars carousel
- Search & filter section
- Latest listings grid

### Car Details
- Full car information
- Seller contact info
- Related cars (optional)

### User Dashboard
- My listings management
- Quick actions (edit, delete)
- Listing statistics

### Admin Panel
- User management
- Car listings management
- Statistics & metrics

---

## 🧪 Testing the Application

### Test User Accounts

**Regular User:**
- Username: `ledianmusliu`
- Password: `password123`

**Admin User:**
- Username: `admin`
- Password: `admin123`

### Test Workflow
1. Register a new account at `/register`
2. Login at `/login`
3. Post a car at `/car/add`
4. Browse cars at `/car`
5. Search using filters at home page
6. View car details at `/car/{id}`
7. Edit/delete your cars at `/my-cars`
8. (Admin only) Access dashboard at `/admin/dashboard`

---

## 🔧 Configuration

### Application Properties
```properties
# Database
spring.datasource.url=jdbc:postgresql://localhost:5432/car_selling_db
spring.datasource.username=postgres
spring.datasource.password=password

# Hibernate
spring.jpa.hibernate.ddl-auto=create-drop
spring.jpa.show-sql=true

# Thymeleaf
spring.thymeleaf.cache=false

# Server
server.port=8080
```

### Security Configuration
Located in: `src/main/java/examples/mobilemk/config/SecurityConfig.java`

**Public Routes:**
- `/`, `/home`, `/index`
- `/register`, `/login`
- `/api/cars/**`
- `/css/**`, `/js/**`, `/images/**`

**Admin Routes:**
- `/admin/**`

**User Routes:**
- `/car/add`, `/car/edit/**`, `/car/delete/**`
- `/my-cars`

---

## 🐛 Troubleshooting

### Database Connection Issues
- Ensure PostgreSQL is running
- Check database credentials in `application.properties`
- Verify database exists: `CREATE DATABASE car_selling_db;`

### Login Issues
- Clear browser cookies
- Check user is enabled in database
- Verify password is correct

### Page Not Found (404)
- Ensure templates are in `src/main/resources/templates/`
- Check template names match controller return values
- Verify static resources are in `src/main/resources/static/`

---

## 📖 Documentation

### Entity Relationships
```
User (1) ─────── (Many) Car
  └─ Cars
     └─ Images (1) ─────── (Many) CarImage
```

### Authentication Flow
1. User registers with username, email, password
2. Password is encrypted using BCryptPasswordEncoder
3. User logs in with credentials
4. Spring Security validates credentials
5. Session token is issued
6. Protected resources check role/authentication

### Service Layer
- **UserService**: Registration, user management
- **CarService**: CRUD operations, search/filter
- Each service handles business logic and validation

---

## 🚀 Deployment

### Build JAR
```bash
mvn clean package
java -jar target/mobileMK-0.0.1-SNAPSHOT.jar
```

### Docker (Optional)
Create `Dockerfile`:
```dockerfile
FROM openjdk:25
COPY target/mobileMK-0.0.1-SNAPSHOT.jar app.jar
ENTRYPOINT ["java", "-jar", "app.jar"]
```

Build and run:
```bash
docker build -t carsell .
docker run -p 8080:8080 -e SPRING_DATASOURCE_URL=jdbc:postgresql://host:5432/car_selling_db carsell
```

---

## 📝 Future Enhancements

- [ ] Image upload functionality
- [ ] Email notifications
- [ ] Message system between users
- [ ] Car comparison feature
- [ ] Wishlist/favorites
- [ ] Reviews and ratings
- [ ] Payment gateway integration
- [ ] SMS notifications
- [ ] Advanced analytics
- [ ] Export listings to PDF

---

## 📄 License

This project is open source and available under the MIT License.

---

## 👨‍💻 Author

CarSell Development Team
- Email: info@carsell.com
- Website: www.carsell.com

---

## 🤝 Contributing

Contributions are welcome! Please:
1. Fork the repository
2. Create a feature branch
3. Commit your changes
4. Push to the branch
5. Create a Pull Request

---

## 📞 Support

For support, email support@carsell.com or open an issue on GitHub.

---

**Happy Car Selling! 🚗✨**
