# Banking Project

A console-based Banking System application implemented in Java. This project simulates fundamental banking operations and serves as a practical demonstration of object-oriented programming concepts in Java.

## Features

- **Account Registration**: Create a new account with a unique Account Number, Name, Password, and initial balance.
- **Secure Login**: Access account features by authenticating with the registered Name and Password.
- **Deposit**: Add funds to an existing account using the Account Number.
- **Withdrawal / Credit**: Withdraw funds from an account after verifying the current balance.
- **Balance Inquiry**: Check the current balance of any registered account.
- **Storage Limit**: Supports managing up to 5 accounts in runtime memory.

## Project Structure

```
BankingProject/
├── BankingProject.iml     # IntelliJ IDEA project configuration file
├── src/
│   └── Main.java          # Core application logic containing BankAccount and BankingProject classes
└── README.md              # Project documentation
```

## Getting Started

### Prerequisites

- Java Development Kit (JDK) 8 or higher.
- A terminal or IDE (such as IntelliJ IDEA or Eclipse).

### Compilation and Execution

1. Clone or download the repository to your local machine.
2. Navigate to the project directory:
   ```bash
   cd "d:/coding/Java Industrial Training/BankingProject"
   ```
3. Compile the Java files:
   ```bash
   javac src/Main.java
   ```
4. Run the application:
   ```bash
   java -cp src BankingProject
   ```

## Usage

When you run the application, a command-line menu will be presented:

```text
----------Bank Menu------------
1. Login/Registration 
2. Deposit 
3. Credit/Withdraw 
4. Check Balance 
5. Exit 
 Enter Choice: 
```

1. **Register/Login**: Select `1` to register a new account or log in to an existing one.
2. **Deposit**: Select `2`, enter the target account number, and specify the deposit amount.
3. **Withdraw**: Select `3`, enter the account number, and specify the withdrawal amount.
4. **Check Balance**: Select `4` and enter the account number to view the current balance.
5. **Exit**: Select `5` to close the application.
