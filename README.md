# Hotel Management System

A comprehensive Java-based Hotel Management System built with Swing GUI and MySQL database. This system provides complete management solutions for hotel operations including room management, customer bookings, food orders, activities, maintenance requests, and billing.

## Features

### 1. **User Authentication**
- Admin and Staff login functionality
- Secure session management using LoginManager singleton
- Role-based access control (ADMIN, STAFF)

### 2. **Room Management**
- View all rooms with detailed information
- Track room status (AVAILABLE, OCCUPIED, MAINTENANCE)
- Room types: SINGLE, DOUBLE, TWO_SHARING, THREE_SHARING
- Room pricing and occupancy details

### 3. **Customer Management**
- Register new customers
- View and manage customer information
- Track customer bookings and check-in/check-out dates

### 4. **Booking Management**
- Create new bookings
- View active and completed bookings
- Track booking status (ACTIVE, COMPLETED, CANCELLED)
- Calculate total amounts and manage booking details

### 5. **Food Management**
- Manage food menu items
- Create and track food orders
- Support multiple meal times (MORNING, AFTERNOON, DINNER, SNACKS)
- Track order status (PENDING, PREPARING, DELIVERED, CANCELLED)

### 6. **Activities Management**
- Add and manage hotel activities
- Track activity pricing and availability
- Book activities for customers with slot management

### 7. **Maintenance Management**
- Create maintenance requests for rooms
- Request types: CLEANING, REPAIR
- Assign maintenance tasks to staff
- Track request status: PENDING → IN_PROGRESS → COMPLETED
- Staff can update progress on assigned tasks

### 8. **Billing & Payments**
- Generate and track payments
- Calculate taxes and total amounts
- Maintain payment history

## System Architecture

```
Hotel Management System
├── hotel/
│   ├── Main.java                 # Application entry point
│   ├── DBConnection.java         # Database connection handler
│   ├── LoginManager.java         # Session management singleton
│   ├── SetupMaintenance.java    # Maintenance table setup
│   ├── MigrationRunner.java      # Database migrations
│   ├── models/                   # Data model classes
│   ├── dao/                      # Database access objects
│   │   ├── RoomDAO.java
│   │   ├── CustomerDAO.java
│   │   ├── BookingDAO.java
│   │   ├── FoodDAO.java
│   │   ├── ActivityDAO.java
│   │   ├── MaintenanceRequestDAO.java
│   │   └── PaymentDAO.java
│   └── ui/                       # User interface components
│       ├── LoginFrame.java       # Login screen
│       ├── AdminDashboard.java   # Admin main dashboard
│       ├── StaffDashboard.java   # Staff main dashboard
│       ├── admin/                # Admin management panels
│       │   ├── RoomsManagement.java
│       │   ├── CustomersManagement.java
│       │   ├── BookingsManagement.java
│       │   ├── FoodManagement.java
│       │   ├── ActivitiesManagement.java
│       │   ├── MaintenanceManagement.java
│       │   └── BillingManagement.java
│       └── staff/                # Staff management panels
│           ├── StaffMaintenancePanel.java
│           └── StaffTasksPanel.java
├── sql/
│   ├── create_maintenance_table.sql
│   └── upgrade_phase1.sql
└── setup_db.sql                  # Initial database schema
```

## Database Schema

### Key Tables

**users** - User authentication and roles
```sql
- id (INT, PK, AUTO_INCREMENT)
- username (VARCHAR(50), UNIQUE)
- password (VARCHAR(50))
- role (ENUM: 'ADMIN', 'STAFF')
```

**rooms** - Room inventory
```sql
- room_no (INT, PK, AUTO_INCREMENT)
- room_number (VARCHAR(10), UNIQUE)
- type (ENUM: 'SINGLE', 'DOUBLE', 'TWO_SHARING', 'THREE_SHARING')
- price (DECIMAL(10,2))
- status (ENUM: 'AVAILABLE', 'OCCUPIED', 'MAINTENANCE')
- ac (TINYINT) - Air conditioning availability
- capacity (INT) - Room capacity
```

**maintenance_requests** - Maintenance tracking
```sql
- id (INT, PK, AUTO_INCREMENT)
- room_no (INT, FK → rooms)
- request_type (ENUM: 'CLEANING', 'REPAIR')
- description (TEXT)
- assigned_staff (VARCHAR(100))
- status (ENUM: 'PENDING', 'IN_PROGRESS', 'COMPLETED')
- created_at (TIMESTAMP)
- updated_at (TIMESTAMP)
```

**bookings** - Booking management
```sql
- id (INT, PK, AUTO_INCREMENT)
- customer_id (INT, FK → customers)
- room_id (INT, FK → rooms)
- checkin (DATE)
- checkout (DATE)
- total_amount (DECIMAL(10,2))
- status (ENUM: 'ACTIVE', 'COMPLETED', 'CANCELLED')
```

**food_menu** - Food items catalog
```sql
- id (INT, PK, AUTO_INCREMENT)
- meal_time (ENUM: 'MORNING', 'AFTERNOON', 'DINNER', 'SNACKS')
- dish_name (VARCHAR(100))
- price (DECIMAL(10,2))
- available (BOOLEAN)
```

**orders** - Food orders
```sql
- id (INT, PK, AUTO_INCREMENT)
- customer_id (INT, FK → customers)
- dish_id (INT, FK → food_menu)
- quantity (INT)
- order_date (TIMESTAMP)
- order_status (ENUM: 'PENDING', 'PREPARING', 'DELIVERED', 'CANCELLED')
```

**activities** - Hotel activities
```sql
- id (INT, PK, AUTO_INCREMENT)
- activity_name (VARCHAR(100))
- price (DECIMAL(10,2))
- available (BOOLEAN)
```

**payments** - Payment tracking
```sql
- id (INT, PK, AUTO_INCREMENT)
- customer_id (INT, FK → customers)
- booking_id (INT, FK → bookings)
- amount (DECIMAL(10,2))
- tax (DECIMAL(10,2))
- total (DECIMAL(10,2))
- created_at (TIMESTAMP)
```

## Installation & Setup

### Prerequisites
- Java 8 or higher
- MySQL Server 5.7 or higher
- MySQL Connector/J (included: mysql-connector-j-8.0.33.jar)

### Database Setup

1. **Install MySQL Server** and ensure it's running on localhost:3306

2. **Create the database and tables:**
   ```bash
   mysql -u root -p < setup_db.sql
   ```

3. **Run migrations (if needed):**
   ```bash
   mysql -u root -p hotel_db < sql/upgrade_phase1.sql
   ```

4. **Database credentials in DBConnection.java:**
   ```java
   private static final String URL = "jdbc:mysql://localhost:3306/hotel_db";
   private static final String USER = "root";
   private static final String PASSWORD = "your_password";
   ```

### Compilation

```bash
# Navigate to project directory
cd c:\Users\ggoma\OneDrive\Documents\HOTELMANAGEMENTSYSTEM

# Compile all Java files
javac -d . hotel\*.java hotel\models\*.java hotel\dao\*.java hotel\ui\*.java hotel\ui\admin\*.java hotel\ui\staff\*.java
```

### Running the Application

```bash
# Run with MySQL connector in classpath
java -cp ".;C:\Users\ggoma\Downloads\mysql-connector-j-8.0.33\mysql-connector-j-8.0.33\mysql-connector-j-8.0.33.jar" hotel.Main
```

## Usage Guide

### Login
1. Launch the application
2. Login credentials:
   - **Admin**: username: `admin`, password: `admin123`
   - **Staff**: Create account or use provided credentials

### For Admins
1. **Rooms**: View, add, and manage rooms
2. **Customers**: Register and manage customer information
3. **Bookings**: Create and track bookings
4. **Food Menu**: Manage food items and pricing
5. **Activities**: Add and manage activities
6. **Maintenance**: Assign maintenance tasks to staff
7. **Billing**: Generate and track payments

### For Staff
1. **My Tasks**: View assigned maintenance requests
2. **Update Progress**: Mark tasks as IN_PROGRESS or COMPLETED
3. **Task Details**: View room numbers and request descriptions

## Default Credentials

| Role  | Username | Password   |
|-------|----------|-----------|
| Admin | admin    | admin123  |

## Important Notes

- The maintenance status values are: `PENDING`, `IN_PROGRESS`, `COMPLETED`
- Room status values are: `AVAILABLE`, `OCCUPIED`, `MAINTENANCE`
- All timestamps are stored in MySQL TIMESTAMP format (UTC)
- Database uses UTF-8 character encoding
- Ensure MySQL connector JAR is in the correct path before running

## Troubleshooting

### "Connection refused" error
- Verify MySQL Server is running on localhost:3306
- Check DBConnection.java credentials match your MySQL setup

### "Table doesn't exist" error
- Run setup_db.sql to create all tables
- Run sql/upgrade_phase1.sql for migrations

### "Data truncated for column 'status'" error
- Ensure maintenance_requests table uses correct ENUM values
- Run SetupMaintenance.java or recreate the table

### MySQL Connector not found
- Ensure mysql-connector-j-8.0.33.jar is in the correct path
- Update the classpath in compilation/run commands if needed

## Future Enhancements

- Email notifications for bookings and maintenance
- SMS alerts for staff
- Mobile app integration
- Advanced reporting and analytics
- Guest feedback and ratings system
- Automated cleaning schedules
- Inventory management
- Multi-hotel support

## License

This project is for educational purposes.

## Contact & Support

For issues or questions, please refer to the database schema and ensure all tables are properly created with correct ENUM values.

---

**Version**: 1.0  
**Last Updated**: November 15, 2025
