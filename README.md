# Banking Management System

A desktop-based banking management system developed in Java using Java Swing and JFrame. The application provides basic banking operations such as account creation, deposits, withdrawals, PIN updates, and mini statement generation.

## Features

* Create a new bank account
* Generate a unique account ID
* Secure user login using account credentials
* Deposit money
* Withdraw money
* Update account PIN
* Check account balance
* View mini statement
* Transaction history management
* Input validation and error handling
* User-friendly graphical interface

## Technologies Used

* **Java**
* **Java Swing**
* **JFrame**
* **JDBC** *(if used)*
* **MySQL** *(if used)*
* **Object-Oriented Programming (OOP)**

## Project Structure

```text
Banking-Management-System/
│
├── src/
│   ├── Login.java
│   ├── Signup.java
│   ├── MainClass.java
│   ├── Deposit.java
│   ├── Withdraw.java
│   ├── PinChange.java
│   ├── MiniStatement.java
│   └── ...
│
├── icons/
│   └── Application images and icons
│
├── README.md
└── ...
```

## Main Functionalities

### Account Creation

New users can register and create a bank account by providing the required personal and account information. After registration, the system generates an account ID that can be used for login.

### Deposit

Users can deposit money into their bank account. The account balance is updated after a successful transaction.

### Withdrawal

Users can withdraw money from their account. The system validates the available balance before processing the transaction.

### PIN Update

Users can securely update their account PIN through the PIN change functionality.

### Mini Statement

Users can view a mini statement containing recent account transactions, including deposits and withdrawals.

## Application Workflow

```text
Start Application
       │
       ▼
     Login
       │
       ├── New User ──► Create Account
       │                    │
       │                    ▼
       │               Generate Account ID
       │
       ▼
   Main Dashboard
       │
       ├── Deposit
       ├── Withdraw
       ├── Check Balance
       ├── Update PIN
       └── Mini Statement
```

## Object-Oriented Programming Concepts

The project applies important Java OOP concepts, including:

* Classes and Objects
* Encapsulation
* Abstraction
* Methods and Constructors
* Exception Handling
* Modular Programming

## How to Run the Project

### Prerequisites

Make sure you have installed:

* Java Development Kit (JDK)
* IntelliJ IDEA, Eclipse, or NetBeans
* MySQL Server *(if the project uses MySQL)*

### Steps

1. Clone the repository:

```bash
git clone https://github.com/your-username/banking-management-system.git
```

2. Open the project in your preferred Java IDE.

3. Configure the database connection if JDBC and MySQL are used.

4. Compile and run the main application class.

## Future Improvements

* Add money transfer between accounts
* Implement password hashing and stronger authentication
* Add an admin dashboard
* Add online banking functionality
* Improve database security
* Add transaction export as PDF
* Add account deletion functionality

## Author

**Meet Dobariya**

Master's Student in IT Engineering
Germany

## License

This project is created for educational and learning purposes.
