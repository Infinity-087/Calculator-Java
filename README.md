# Java Calculator: CS 122 Term Project (Group 4)

A command-line calculator built in Java that supports both **Standard** and **Scientific** modes, input validation, and an automatic calculation history.

## Team Members
* **Joel Corona**
* **William Irizarry**
* **Jassiel Avila**

## Features
* **Two Calculator Modes:**
  * **Standard Mode:** Supports addition (`+`), subtraction (`-`), multiplication (`*`), and division (`/`) across 2 to 100 numbers.
  * **Scientific Mode:** Inherits all standard operations and adds trigonometric functions (`sin`, `cos`, `tan`) in radians.
* **Input Validation and Crash Prevention:** Checks modes, operators, numbers (`hasNextDouble()` / `hasNextInt()`), and division by zero so invalid input does not crash the program.
* **Calculation History:** Stores the last 10 valid calculations in an array (`String[]`) and displays them when exiting the program.

## Project Structure
* `MyCalculator.java`: Main entry point. Handles user prompts, input validation, and program flow.
* `Calculator.java`: Base class with the standard operations and the division by zero check.
* `ScientificCalculator.java`: Subclass that extends `Calculator` to add `sin`, `cos`, and `tan`.
* `CalculationHistory.java`: Keeps a 10 slot array of recent calculations.

## How to Run
1. Clone or download this repository:
   ```bash
   git clone https://github.com/Infinity-087/Calculator-Java.git
   cd Calculator-Java
   ```
2. Compile and run:
   ```bash
   javac *.java
   java MyCalculator
   ```
