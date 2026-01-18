# Time-based Greeting System (JavaBasics_Task_27_V0.1)

## 📖 Description
This project simulates an adaptive greeting system. It utilizes **Multi-Branch Conditional Logic** to analyze time-of-day data and return a context-specific greeting.

The primary goal is to demonstrate the effective use of the `if-else if-else` structure to manage multiple logical paths.

## 📋 Requirements Compliance
Task 27:
**Create an application that changes the greeting based on the time.**

**Requirements:**
- Declare an `int` variable named `currentHour` and assign it the value `20`.
- Use an `if-else if-else` operator to select the greeting.
- If `currentHour` is less than `12`, display: `"Good morning!"`.
- If `currentHour` is between `12` and `18` (inclusive), display: `"Good afternoon!"`.
- In all other cases, display: `"Good evening!"`.

## 🚀 Architectural Stack
- **Multi-Branch Logic**: Implementation of `if-else if-else` for complex decision mapping.
- **Range Validation**: Using relational operators (`<`, `<=`) to define specific time boundaries.
- **Clean Code Localization**: Codebase and documentation are fully localized in English.

## 🏗️ Implementation Details
- **Logic Flow**: Sequential evaluation of time ranges to ensure the correct greeting is selected.
- **Clean Code**: The entire code base, including comments and user interface, is localized according to the Clean Code convention.

## 🛠 Features
* **Adaptive Feedback**: Real-time response based on numeric time input.
* **Efficient Branching**: Minimal logical checks to reach the correct output.

## 📋 Expected result
```text
Good evening!
```

## 💻 Code Example

Project Structure:

    src/com/yurii/pavlenko/
                    └── Task_27_App.java # Main Entry Point & Greeting Logic

Code
```java
package com.yurii.pavlenko;

/**
 * Task_27_App: Time-based Greeting System.
 * Demonstrates multi-branch conditional logic (if-else if-else)
 * to provide appropriate greetings based on the hour of the day.
 */
public class Task_27_App {
    public static void main(String[] args) {
        // Initialize the current hour as per task requirements
        int currentHour = 20;

        // Multi-branch logic to determine the greeting
        if (currentHour < 12) {
            // Morning greeting for hours 0-11
            System.out.println("Good morning!");
        } else if (currentHour <= 18) {
            // Afternoon greeting for hours 12-18
            System.out.println("Good afternoon!");
        } else {
            // Evening greeting for all other cases (19-23)
            System.out.println("Good evening!");
        }
    }
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
