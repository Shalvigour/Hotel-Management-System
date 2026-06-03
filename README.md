# 🏨 Hotel Management System

> A desktop-based Hotel Management System built in Java with a GUI interface, role-based access for Admin and Receptionist, and MySQL database integration.

---

## 📌 Overview

A full-featured Hotel Management System that handles day-to-day hotel operations including employee management, room allocation, customer check-in/check-out, and billing — all through an intuitive Java Swing interface.

---

## ✨ Features

| Module | Functionality |
|--------|--------------|
| 🔐 **Login** | Secure credential-based login with MySQL authentication |
| 🏠 **Dashboard** | Role selector — Admin or Receptionist |
| 👔 **Admin Panel** | Add employees, manage rooms |
| 🛎️ **Reception Panel** | New customer form, room search, employee info, customer info, check-out |
| 🛏️ **Room Management** | Filter by bed type, availability status, cleaning status |
| 👤 **New Customer** | Check-in form with ID proof, room assignment, deposit tracking |
| 💳 **Check-Out** | Billing, remaining balance calculation, room status update |
| 👨‍💼 **Employee Records** | View all employee details in a scrollable table |
| 📋 **Customer Records** | View all active customers sorted by room number |

---

## 🛠️ Tech Stack

| Layer | Technology |
|-------|-----------|
| **Language** | Java |
| **GUI** | Java Swing, AWT |
| **Database** | MySQL |
| **DB Connector** | mysql-connector-java-8.0.28 |
| **Table Rendering** | rs2xml (DbUtils) — `net.proteanit.sql.DbUtils` |
| **IDE** | IntelliJ IDEA |

---

## 📁 Project Structure

```
Hotel_Management_System/
│
├── src/
│   └── Hotel/Management/System/
│       ├── Splash.java          # Splash screen (entry point)
│       ├── Login.java           # Login screen with DB authentication
│       ├── Dashboard.java       # Role selection (Admin / Receptionist)
│       ├── Admin.java           # Admin panel
│       ├── Reception.java       # Receptionist panel
│       ├── AddEmployee.java     # Add employee form
│       ├── AddRoom.java         # Add room form
│       ├── NewCustomer.java     # Customer check-in form
│       ├── CheckOut.java        # Customer check-out & billing
│       ├── Room.java            # Room search & filter
│       ├── Employee.java        # Employee records table
│       ├── Customer.java        # Customer records table
│       └── conn.java            # Database connection (uses env variable)
│
├── icons/                       # UI icons and images (NOT pushed to GitHub)
├── mysql-connector-java-8.0.28.jar
├── Hotel_Management_System.iml
├── .gitignore
└── README.md
```

> ⚠️ **Note:** The `icons/` folder and compiled `out/` directory are not included in this repository. See setup instructions below to add them locally.

---

## 🗄️ Database Setup

Create a MySQL database named `hotelMS` and run the following:

```sql
CREATE DATABASE hotelMS;
USE hotelMS;

CREATE TABLE login (
    username VARCHAR(50),
    password VARCHAR(50)
);

CREATE TABLE employee (
    name VARCHAR(50),
    age INT,
    gender VARCHAR(10),
    job_role VARCHAR(50),
    salary INT,
    phone VARCHAR(15),
    aadhar VARCHAR(20),
    email VARCHAR(50)
);

CREATE TABLE room (
    roomnumber INT PRIMARY KEY,
    availability VARCHAR(20),
    cleaning_status VARCHAR(20),
    price INT,
    bed_type VARCHAR(20)
);

CREATE TABLE customer (
    ID_Type VARCHAR(30),
    ID_Number VARCHAR(30),
    name VARCHAR(50),
    gender VARCHAR(10),
    Room_Number INT,
    Time VARCHAR(100),
    Deposit INT
);

-- Insert a default admin login
INSERT INTO login VALUES ('admin', 'admin123');
```

---

## ⚙️ Setup & Run

### Prerequisites
- Java JDK 8 or above → [Download](https://www.oracle.com/java/technologies/downloads/)
- MySQL Server → [Download](https://dev.mysql.com/downloads/)
- IntelliJ IDEA → [Download](https://www.jetbrains.com/idea/)

### Steps

**1. Clone the repository**
```bash
git clone https://github.com/Shalvigour/Hotel-Management-System.git
cd Hotel-Management-System
```

**2. Add the `icons/` folder**

The icons folder is not included in the repo. Place your `icons/` folder inside `src/` so the path becomes:
```
src/icon/splash.gif
src/icon/login2.png
src/icon/Dashboard.gif
... etc.
```

**3. Configure database credentials**

Create a file named `db.properties` in the `src/` folder:
```
DB_URL=jdbc:mysql://localhost:3306/hotelMS
DB_USER=your_mysql_username
DB_PASSWORD=your_mysql_password
```

Then update `conn.java` to read from this file (see note below).

**4. Add JAR dependencies in IntelliJ**
- `File` → `Project Structure` → `Libraries` → `+`
- Add `mysql-connector-java-8.0.28.jar`
- Add `rs2xml.jar` (for DbUtils)

**5. Run the project**
- Open IntelliJ IDEA → `Open` → select project folder
- Run `Splash.java` as the entry point

---

## 🔐 Security Note

> ⚠️ **Database credentials are NOT hardcoded in this repository.**
> 
> The original `conn.java` connects to a local MySQL instance. Before running, configure your own credentials either via `db.properties` or by directly editing `conn.java` locally. **Never commit real passwords to GitHub.**

---

## 🚫 What's Not Included in This Repo

| Excluded Item | Reason |
|--------------|--------|
| `icons/` folder | Contains image assets — add locally |
| `out/` directory | Compiled bytecode — auto-generated on build |
| `.idea/` folder | IDE-specific settings |
| `db.properties` | Contains sensitive DB credentials |

---

## 🎯 Key Concepts Demonstrated

- Multi-window Java Swing application architecture
- Role-based access control (Admin vs Receptionist)
- JDBC with MySQL for CRUD operations
- Real-time data rendering using `rs2xml` / `DbUtils`
- Event-driven programming with `ActionListener`
- Splash screen with timed transition

---

## 👩‍💻 Author

**Shalvi Gaur** — [GitHub](https://github.com/Shalvigour)
