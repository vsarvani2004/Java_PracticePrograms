# Electricity Bill Generator

## Overview

The Electricity Bill Generator is a beginner-friendly Java console application that calculates an electricity bill based on the number of units consumed by a household.
The program determines the applicable per-unit rate, calculates the base bill, applies an additional service charge when the bill exceeds a specified threshold, and displays the final payable amount.

## Features

- Accepts electricity consumption in units from the user.
- Applies different electricity rates based on consumption ranges.
- Calculates the base electricity bill.
- Adds a service charge of ₹50 when the base bill exceeds ₹1,000.
- Rejects negative unit values as invalid input.
- Displays a clear bill breakdown.

## Electricity Rate Structure

| Electricity Consumption | Rate per Unit |
|-|---:
| 0–100 units | ₹2 |
| 101–200 units | ₹3 |
| 201–300 units | ₹5 |
| Above 300 units | ₹7 |

**Additional Charge:** ₹50 service charge when the base bill exceeds ₹1,000.
*Note: The program applies the rate corresponding to the consumption range to all units consumed.*

## Technologies Used
- Java
- Java Scanner class for user input
- Conditional statements (if-else)

## Sample Execution

**Input:**
Enter electricity consumption (in units): 250

**Output:**
Rate applied to all units = Rs.5
Base bill = 1250
Service charges = Rs.50
Final bill = 1300

## Concepts Practiced

- Java program structure
- User input using Scanner
- Variables and data types
- Arithmetic operations
- Conditional statements
- Nested if-else statements
- Input validation

## How to Run

1. Ensure that Java JDK is installed on your system.
2. Open a terminal in the project directory.
3. Compile the Java program:

```bash
javac ElectricityBillGenerator.java
```

4. Execute the program:

```bash
java ElectricityBillGenerator
```

## Learning Objective

This project demonstrates how basic Java programming concepts can be applied to a practical, real-world billing scenario. It helps strengthen logical thinking, conditional decision-making, arithmetic calculations, and user input handling.
