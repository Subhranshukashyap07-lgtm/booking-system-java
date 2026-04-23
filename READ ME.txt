# 📘 Booking System (Java + MySQL)

## 📌 Description
A console-based Booking System developed using Java and MySQL.  
This project demonstrates basic user management structure with database connectivity using JDBC.

---

## ⚙️ Tech Stack
- Java
- MySQL
- JDBC
- Object-Oriented Programming (OOP)

---

## 🧩 System Architecture

The project is organized into multiple layers:

- **Model Layer** → `User.java` (represents user data)
- **DAO Layer** → `DBConnection.java` (handles database connection)
- **Config Layer** → `db.properties` (stores database credentials)
- **Application Layer** → `Main.java` (user interaction and flow)

---

## 🚀 Features
- User registration (structure implemented)
- User login (planned)
- Database connectivity using external configuration file
- Modular project structure for scalability

---

## 🗃️ Database Configuration

Update the following file before running:


db.properties


Example:

db.url=jdbc:mysql://localhost:3306/bookingdb
db.user=root
db.password=yourpassword


---

## 🧪 How to Run

1. Setup MySQL database
2. Update credentials in `db.properties`
3. Compile:

javac -d . *.java

4. Run:

java com.bookingapp.Main


---

## 📚 Learning Outcomes
- JDBC connection handling using properties file
- Modular project structure (packages)
- Separation of concerns (Model, DAO)
- Scalable backend system design

---

## ⚠️ Note
Some features like login and registration logic are under development.