This project is part of the **Java-Applications** collection and represents foundational Java practice focused on clean design and input validation.

BMI Calculator (Java)

Console Application | Input Validation | Clean Design |

Project Overview

This project is a Java-based BMI (Body Mass Index) Calculator that supports both Imperial and Metric measurement systems.
The application focuses on clean code structure, robust user input validation and separation of concerns, rather than just implementing a simple formula.

The project was developed as part of my progression from beginner-level Java toward more structured, maintainable, and testable code, reflecting real-world software development practices.

 Key Features

- Supports Imperial and Metric BMI calculations

- Pure calculation methods (logic separated from input handling)

- Strong input validation (rejects invalid or negative values)

- Clear BMI category classification

- Single shared Scanner instance (resource-safe)

- User-friendly console interaction

- Technical Concepts Demonstrated

- Object-Oriented Programming (OOP)

- Method parameterisation (pure functions)

- Control flow with switch and loops

- Defensive programming and validation

- Separation of responsibilities between classes

- Console-based application design

🗂 Project Structure

src/
├── BMICalculator.java   // Core BMI calculation logic
├── UserInput.java       // User input handling & validation
└── Main.java            // Application entry point

How It Works

1. User selects BMI system (Imperial or Metric)

2. Application prompts for height and weight

3. Inputs are validated to ensure correctness

4. BMI is calculated using the selected system

5. BMI category is determined and displayed
 
How to Run

Prerequisites:

- Java JDK 8 or later

- Command line or any Java IDE (IntelliJ IDEA, Eclipse, VS Code)

Steps:

- Compile
javac Main.java BMICalculator.java UserInput.java

- Run
java Main

- Follow the on-screen prompts to:

* Choose the BMI system (Imperial or Metric)

* Enter height and weight

* View calculated BMI and category

Example Output

Welcome to the BMI calculator app!
Please select the preferred BMI calculation system (Imperial/Metric): Metric
Enter weight in Kilos: 70
Enter height in Meters: 1.72

Your BMI is: 23.66
Your BMI category is: Normal weight

Input Validation & Reliability

- Rejects non-numeric input

- Prevents zero or negative values

- Ensures valid BMI system selection

- Avoids resource leaks by sharing a single Scanner

Design Focus

Although BMI is a simple domain, this project focuses on developing professional coding habits such as:

- Logic decoupled from user interaction

- Reusable calculation methods

- Clean responsibility split across classes

- Readable control flow

- Maintainable structure ready for extension

Why This Project Is in My Portfolio

This project represents my transition from basic Java syntax to structured, maintainable software design. It demonstrates:

- Logical problem-solving

- Attention to data validation and correctness

- Clean separation of concerns

- Willingness to iterate and improve code quality

While the domain is simple, the focus is on how the code is written, not just what it does — which aligns with real-world development standards.

Skills Demonstrated

- Java (OOP, control flow, methods)

- Input validation and defensive programming

- Code readability and maintainability

- Console application design

- Incremental improvement mindset

Designed to show strong fundamentals and readiness to build more complex systems.