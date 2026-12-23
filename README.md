# Online Railway Reservation System

## Project Overview
The Online Railway Reservation System is a Java-based desktop application developed using Java Swing and MySQL. It allows users to log in and manage railway reservation-related operations through a graphical user interface.

## Technologies Used
- Java
- Java Swing (GUI)
- MySQL Database
- JDBC
- IntelliJ IDEA

## Features
- User Login
- User Authentication
- Train Information Management
- Railway Ticket Reservation
- Ticket Cancellation
- Database Connectivity using JDBC

## Project Structure

```text
OnlineReservationSystem/
│
├── src/
│   └── main/
│       └── java/
│           └── com/
│               └── reservation/
│                   ├── dao/
│                   │   ├── UserDAO.java
│                   │   ├── TrainDAO.java
│                   │   └── ReservationDAO.java
│                   ├── database/
│                   │   └── DBConnection.java
│                   ├── gui/
│                   │   ├── LoginFrame.java
│                   │   ├── ReservationFrame.java
│                   │   └── CancellationFrame.java
│                   ├── model/
│                   │   └── Reservation.java
│                   └── Main.java
│
└── README.md
```

## Database Configuration
1. Install MySQL Server.
2. Create a database named `online_reservation`.
3. Configure your database username and password in `DBConnection.java`.
4. Add MySQL Connector/J to the project dependencies.
