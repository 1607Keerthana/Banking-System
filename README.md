# Banking System

## Project Overview

The Banking System is a console-based Java application that simulates basic banking operations. It supports Savings and Current accounts, deposits, withdrawals, fund transfers, account statements, and transaction history management using Object-Oriented Programming concepts.

## Features

* Create Savings Account
* Create Current Account
* Deposit Money
* Withdraw Money
* Transfer Money Between Accounts
* View Account Statement
* Check Account Balance
* Transaction History Tracking
* Minimum Balance Validation for Savings Accounts
* Insufficient Funds Handling
* Auto-Generated Account Numbers

## Technologies Used

* Java 11+
* IntelliJ IDEA
* Object-Oriented Programming (OOP)
* Inheritance
* Polymorphism
* Exception Handling
* HashMap
* ArrayList

## Project Structure

BankingSystem

src

├── com.bankingsystem.models

│   ├── BankAccount.java

│   ├── SavingsAccount.java

│   ├── CurrentAccount.java

│   └── Transaction.java

├── com.bankingsystem.services

│   └── Bank.java

└── com.bankingsystem.main

```
└── Main.java
```

## How to Run

1. Open the project in IntelliJ IDEA.
2. Navigate to:

   * src → com.bankingsystem.main → Main.java
3. Right-click on Main.java.
4. Click Run Main.main().
5. The Banking System menu will appear in the console.

## Sample Menu

===================================

BANKING SYSTEM

===================================

1. Create Savings Account
2. Create Current Account
3. Deposit Money
4. Withdraw Money
5. Transfer Money
6. View Account Statement
7. Check Balance
8. Exit

Enter Choice:

## Business Rules

### Savings Account

* Minimum balance of Rs.500 must be maintained.
* Withdrawal is blocked if balance falls below the minimum balance.

### Current Account

* Withdrawal is allowed only if sufficient balance is available.

### Transactions

* All deposits, withdrawals, and transfers are recorded.
* Transaction history can be viewed through the account statement.

## Learning Outcomes

This project demonstrates:

* Class Design
* Abstract Classes
* Inheritance
* Polymorphism
* Encapsulation
* Collections Framework (HashMap, ArrayList)
* User Input Handling
* Banking Business Logic Implementation

## Author

KEERTHANA A

## Conclusion

This Banking System project successfully implements core banking operations while following Object-Oriented Programming principles and maintaining proper business rules and transaction management.
