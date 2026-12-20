# Student Grade Evaluator

## Overview

Student Grade Evaluator is a Java console-based application that evaluates a student's academic performance based on marks obtained in five subjects.
The program accepts student details and subject marks, validates the input, calculates total marks and average percentage, determines the corresponding grade and displays the final result.
This project demonstrates the use of Java methods, arrays, conditional statements, loops and reusable programming logic.

## Features

- **Student Information:** Accept and display the student's name.
- **Marks Input:** Accept marks for five subjects.
- **Input Validation:** Ensure every mark is between 0 and 100.
- **Total Calculation:** Calculate the sum of marks obtained.
- **Average Calculation:** Calculate the average percentage.
- **Grade Evaluation:** Assign a grade based on the calculated average.
- **Result Display:** Display the student's name, total marks, average and final grade.

## Grading Criteria

| Average Percentage | Grade |
|---|---|
| 90–100 | A |
| 80–89.99 | B |
| 70–79.99 | C |
| 50–69.99 | D |
| Below 50 | F |

## Technologies Used

- Java
- Scanner class
- Arrays
- Methods and return values
- Loops
- Conditional statements (`if-else`)
- Arithmetic operations

## How to Run

Make sure the Java JDK is installed.

1. Open a terminal in this project folder.
2. Compile the Java file:

   ```bash
   javac StudentGradeEvaluator.java
   ```

3. Run the program:

   ```bash
   java StudentGradeEvaluator
   ```

## Sample Interaction

```text
Enter student name: Ananya
Enter marks for 5 subjects:
Subject 1: 85
Subject 2: 90
Subject 3: 78
Subject 4: 92
Subject 5: 85

----- Student Result -----
Student: Ananya
Total: 430.0
Average: 86.00
Grade: B
```

*Sample interaction is illustrative.*

## Concepts Practised

- Java program structure
- User input using Scanner
- Arrays and array traversal
- Methods and method calls
- Parameters and return values
- Boolean validation
- Conditional statements
- Arithmetic operations
- Modular programming and code reusability

## Learning Objectives

- Organise a program into reusable methods.
- Store multiple subject marks in an array.
- Validate user input before performing calculations.
- Calculate total marks and average percentage.
- Apply conditional logic to determine grades.
- Display a structured academic result.

## Possible Future Enhancements

- Support multiple students.
- Add subject-wise grade reports.
- Calculate grade points.
- Include pass/fail status for individual subjects.
- Save student results to a file.
- Store student records in a database.

