# 🏨 Hotel Reservation System

A desktop-based Hotel Reservation System developed using **Java AWT, Java Swing, and JDBC**. The application provides a graphical interface for managing hotel operations, including customer details, room reservations, payments, receipts, and reports.

## 📌 Project Overview

The Hotel Reservation System is designed to simplify hotel management by providing an easy-to-use desktop application. It uses Java Swing and AWT for the graphical user interface and JDBC for database connectivity.

The application connects to an Oracle database to store and retrieve hotel-related information.

## ✨ Features

- **Customer Management:** Manage customer information and details.
- **User Login:** Login interface for accessing the application.
- **Dashboard:** Provides access to different modules of the system.
- **Room Management:** Manage hotel room information.
- **Reservation Management:** Handle hotel room reservations.
- **Payment Management:** Manage customer payments.
- **Receipt Generation:** Generate receipts for transactions.
- **Reports:** View reservation and other hotel-related reports.

## 🛠️ Technologies Used

| Technology | Purpose |
|---|---|
| Java | Core programming language |
| Java AWT | GUI components |
| Java Swing | Desktop application interface |
| JDBC | Database connectivity |
| Oracle Database | Data storage |
| Oracle JDBC Driver | Connecting Java with Oracle DB |

## 📂 Project Structure

```text
hotelreservationsystem/
│
├── .vscode/
│
├── lib/
│   └── ojdbc6.jar
│
├── out/
│
├── receipts/
│
├── src/
│   ├── Customer.java
│   ├── Dashboard.java
│   ├── DBConnection.java
│   ├── Login.java
│   ├── Main.java
│   ├── Payment.java
│   ├── Receipt.java
│   ├── Reports.java
│   ├── Reservation.java
│   └── Room.java
│
└── README.md
```

## ⚙️ Prerequisites

Before running the project, make sure you have:

- Java Development Kit (JDK)
- Oracle Database (Oracle XE or compatible version)
- Oracle JDBC Driver (`ojdbc6.jar`)
- Visual Studio Code or another Java IDE

## 🚀 Installation and Setup

**1. Clone the repository**

```bash
git clone https://github.com/mariyamfatima1167-cell/hotelreservationsystem.git
```

**2. Open the project**

Open the cloned project folder in Visual Studio Code.

**3. Configure the database**

- Start your Oracle Database.
- Create and configure the required database tables.
- Update the database URL, username, and password in `DBConnection.java`.

**4. Configure JDBC Driver**

Make sure the Oracle JDBC driver (`ojdbc6.jar`) is available in the project's `lib` folder and included in the Java classpath.

**5. Run the application**

Run `Main.java` to launch the Hotel Reservation System.

## 🗄️ Database Connectivity

The application uses Java Database Connectivity (JDBC) to communicate with Oracle Database.

The JDBC connection uses:

- Driver: `oracle.jdbc.driver.OracleDriver`
- Database URL: `jdbc:oracle:thin:@localhost:1521:XE`

Update the connection credentials according to your local database configuration.

## 🎯 Project Objective

The main objective of this project is to develop a desktop-based hotel management application that simplifies customer management, room reservations, payment processing, and report generation while demonstrating practical implementation of Java GUI programming and database connectivity.

## 👩‍💻 Author

**Mariyam Fatima**

GitHub: [mariyamfatima1167-cell](https://github.com/mariyamfatima1167-cell)

---

⭐ If you find this project interesting, consider giving the repository a star!
