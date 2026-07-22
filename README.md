# Java Calculator

A simple command-line calculator application written in Java. This project allows users to perform basic arithmetic operations by entering two numbers and selecting an operation from a menu.

## Features

- ➕ Addition
- ➖ Subtraction
- ✖️ Multiplication
- ➗ Division
- ❌ Prevents division by zero
- 🖥️ User-friendly command-line interface
- 🔢 Accepts decimal (double) values as input

## Technologies Used

- Java
- Scanner Class
- Eclipse IDE (or any Java IDE)

## How It Works

1. Enter the first number.
2. Enter the second number.
3. Choose an operation:
   - 1 = Addition
   - 2 = Subtraction
   - 3 = Multiplication
   - 4 = Division
4. The program displays the result.

## Example

```text
Enter the first number
10

Enter the second number
5

Choose the operation
1 Addition
2 Subtraction
3 Multiplication
4 Division

3

Result 50.0
```

## Project Structure

```text
src/
└── day3/
    └── Calctulator.java
```

## How to Run

1. Clone this repository.

```bash
git clone https://github.com/your-username/java-calculator.git
```

2. Open the project in Eclipse or any Java IDE.

3. Compile and run `Calctulator.java`.

## Learning Objectives

This project demonstrates:

- Taking user input using the `Scanner` class
- Using `if-else` statements for decision-making
- Performing arithmetic operations
- Handling invalid input choices
- Preventing division by zero

## Future Improvements

- Fix the class name typo (`Calctulator` → `Calculator`)
- Use `switch` statements instead of multiple `if-else` conditions
- Add support for more mathematical operations
- Allow multiple calculations without restarting the program
- Improve input validation

