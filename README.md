# Smart Banking System

A modular Java banking application demonstrating OOP design, custom exception handling, and real-world Git workflows.

## Architecture
- BankAccount.java: Account model & summary reporting
- TransactionService.java: Deposit, withdrawal, and transfer logic
- InsufficientFundsException.java: Custom checked exception for overdraft protection
- InterestCalculator.java: Annual interest utility
- Main.java: Entry point & simulation

## How to Run
1. javac *.java
2. java Main

## Sample Output
Deposited $1500.0 to Ganesh
Withdrew $2000.0 from Ganesh
Deposited $2000.0 to Ganesh Savings
Transferred $2000.0 from Ganesh to Ganesh Savings
Account [ACC101] - Holder: Ganesh | Balance: $4500.0
Account [ACC102] - Holder: Ganesh Savings | Balance: $4000.0
Annual Interest on Savings: $180.0
