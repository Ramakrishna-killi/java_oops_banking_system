# 🏦 Bank Account System (Java OOP + JDBC)

## 📌 Project Overview

This is a **mini banking system** built using **core Java (OOP principles)** and **JDBC** for database interaction.
The main goal of this project is to demonstrate strong understanding of **Object-Oriented Programming concepts** in a real-world scenario.

---

## 🚀 Features

* Create Bank Account (Savings / Current)
* Deposit Money
* Withdraw Money
* Maintain Transaction History
* MySQL Database Integration using JDBC

---

## 🧠 OOP Concepts Implemented

### 1. Encapsulation

* `balance` is private/protected and modified only through methods
* Ensures data integrity (no invalid state)

### 2. Inheritance

* `SavingsAccount` and `CurrentAccount` extend `Account`

### 3. Polymorphism

* `withdraw()` method behaves differently for each account type

### 4. Abstraction

* `Account` is an abstract class defining common behavior

### 5. Composition

* `AccountService` uses `AccountRepository` and `TransactionRepository`

---

## 🧱 Project Structure

```
com.bankapp
 ├── model         # Entity classes (Account, Transaction, etc.)
 ├── service       # Business logic (deposit, withdraw)
 ├── repository    # Database interaction (JDBC)
 ├── config        # DB connection (Singleton)
 └── main          # Entry point
```

---

## 🗄️ Database Schema

### accounts

| Column  | Type     |
| ------- | -------- |
| id      | INT (PK) |
| type    | VARCHAR  |
| balance | DOUBLE   |

### transactions

| Column     | Type      |
| ---------- | --------- |
| id         | INT (PK)  |
| account_id | INT       |
| type       | VARCHAR   |
| amount     | DOUBLE    |
| created_at | TIMESTAMP |

---

## ⚙️ Setup Instructions

### 1. Clone Repository

```bash
git clone https://github.com/your-username/bank-account-system.git
```

### 2. Add MySQL Driver (Non-Maven Project)

* Download MySQL Connector/J
* Add `.jar` file to **project classpath**

### 3. Configure Database

Update DB credentials in:

```
DBConnection.java
```

```java
jdbc:mysql://localhost:3306/bankdb
username: root
password: your_password
```

### 4. Run Application

Run:

```
Main.java
```

---

## 🔄 Application Flow

1. Create Account → stored in DB
2. Fetch account details
3. Perform deposit/withdraw
4. Update balance in DB
5. Record transaction

---

## ⚠️ Limitations (Honest Review)

* No connection pooling (uses basic JDBC)
* No transaction management (ACID not fully handled)
* No concurrency handling
* Simple console-based flow

---

## 🚀 Future Improvements

* Add transfer between accounts (with DB transactions)
* Use Connection Pool (HikariCP)
* Add REST APIs (Spring Boot)
* Implement authentication & authorization
* Add unit testing

---

## 🎯 Key Learnings

* Applying OOP concepts in real-world systems
* Layered architecture (service, repository)
* JDBC integration without frameworks
* Writing maintainable and scalable code

---

## 📣 Interview Explanation (Short Pitch)

> Built a banking system using Java OOP principles. Used abstraction, inheritance, and polymorphism to design account types, and encapsulation for data safety. Implemented JDBC-based persistence with layered architecture separating business logic and database access.

---

## 👨‍💻 Author

Your Name

---
