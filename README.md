# 🏦 Bank Management System

A console-based Bank Management System developed using Core Java and Object-Oriented Programming concepts.

## Features
- Create Savings and Current accounts
- View all bank accounts
- Search accounts
- Deposit and withdraw money
- Transfer money between accounts
- Check account balance
- View transaction history
- Validate customer details and transaction amounts

## Technologies
- Java 21
- Core Java
- Object-Oriented Programming
- Collections Framework (`Map`, `LinkedHashMap`, `ArrayList`)
- Java Date and Time API

## OOP Concepts
- **Encapsulation:** Account and customer data are kept private and accessed through methods.
- **Inheritance:** SavingsAccount and CurrentAccount extend BankAccount.
- **Abstraction:** BankAccount defines common account behaviour.
- **Polymorphism:** Account-specific withdrawal rules are implemented through method overriding.

## Project Structure
```text
Bank-Management-System/
│
├── src/
│   ├── main/
│   │   └── BankApplication.java
│   │
│   ├── model/
│   │   ├── BankAccount.java
│   │   ├── Customer.java
│   │   ├── SavingsAccount.java
│   │   ├── CurrentAccount.java
│   │   └── Transaction.java
│   │
│   └── service/
│       ├── BankService.java
│       └── BankServiceImpl.java
│
├── .gitignore
└── README.md

## Account Rules
- Savings Account: minimum balance of ₹1,000.
- Current Account: overdraft limit of ₹5,000.
- Mobile number must contain 10 digits and start with 6, 7, 8, or 9.
- Email address must have a valid format.
- Transaction amounts must be greater than zero.

## How to Run

### Using an IDE
1. Import or open this project in Eclipse, IntelliJ IDEA, or another Java IDE.
2. Make sure JDK 21 (or compatible) is configured.
3. Run `main.BankApplication`.

### Using Command Prompt / Terminal
Run these commands from the project root:

```bash
javac -d out src/model/*.java src/service/*.java src/main/*.java
java -cp out main.BankApplication
```

## Application Menu
1. Create Account
2. View All Accounts
3. Search Account
4. Deposit Money
5. Withdraw Money
6. Transfer Money
7. Check Balance
8. Transaction History
9. Exit

## Note
This is an in-memory console application. Account and transaction data are cleared when the application is closed. It does not currently use a database.

## Author
Naluvala Srija
 [@Srija50295](https://github.com/Srija50295)
