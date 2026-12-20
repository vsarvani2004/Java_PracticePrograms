# ATM Menu Simulator

## Overview

ATM Menu Simulator is a Java console-based application that simulates basic ATM operations. Users can enter an initial account balance, check their balance, deposit money, withdraw money and exit through an interactive menu.

The project demonstrates the use of Java loops, conditional statements, switch-case and basic input validation to implement a simple banking workflow.

## Features

- **Initial Balance:** Accept an initial account balance from the user.
- **Check Balance:** Display the current account balance.
- **Deposit Money:** Deposit a positive amount into the account.
- **Withdraw Money:** Withdraw money when sufficient balance is available.
- **Input Validation:** Reject negative initial balances and invalid transaction amounts.
- **Insufficient Balance Check:** Prevent withdrawals exceeding the available balance.
- **Interactive Menu:** Continue performing operations until the user chooses to exit.
- **Updated Balance:** Display the account balance after successful transactions.

## Technologies Used

- Java
- Scanner class
- Variables and arithmetic operations
- Conditional statements (`if-else`)
- Switch-case
- `do-while` loop
- Basic input validation

## How to Run

Make sure Java JDK is installed.

1. Open the project folder in your terminal or IDE.
2. Compile the Java file:

   ```bash
   javac ATMMenuSimulator.java
   ```

3. Run the program:

   ```bash
   java ATMMenuSimulator
   ```

## Sample Interaction

```text
Enter initial balance: Rs.5000

========== ATM MENU ==========
1. Check Balance
2. Deposit
3. Withdraw
4. Exit
Enter your choice: 1
Current Balance: Rs.5000.00

========== ATM MENU ==========
1. Check Balance
2. Deposit
3. Withdraw
4. Exit
Enter your choice: 2
Enter deposit amount: Rs.1000
Deposit successful.
Updated Balance: Rs.6000.00

========== ATM MENU ==========
1. Check Balance
2. Deposit
3. Withdraw
4. Exit
Enter your choice: 3
Enter withdrawal amount: Rs.2000
Withdrawal successful.
Updated Balance: Rs.4000.00

========== ATM MENU ==========
1. Check Balance
2. Deposit
3. Withdraw
4. Exit
Enter your choice: 4
Thank you for using the ATM!
```

*Sample interaction is illustrative.*

## Concepts Practised

- Java program structure
- User input using Scanner
- Variables and data types
- Arithmetic operations
- Conditional statements
- Switch-case
- `do-while` loops
- Menu-driven programming
- Input validation
- Basic balance management

## Learning Objective

The objective of this project is to develop practical Java programming skills by implementing a menu-driven application involving repeated operations, decision-making, transaction validation and balance updates.

## Future Enhancements

- Multiple bank accounts
- PIN authentication
- Transaction history
- Daily withdrawal limits
- Object-oriented account management
- Database integration
