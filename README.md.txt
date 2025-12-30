# LearnTrack [Student & Course Management System]

LearnTrack is a console-based management system built using **Core Java**. It allows administrators to manage students, courses, and 
enrollments through a clean, menu-driven interface.

## 🚀 Project Overview
This project was developed to demonstrate core Java fundamentals and Object-Oriented Programming (OOP) principles. 
It manages data in-memory using the Java Collections Framework.

## ✨ Key Features
- **Student Management**: Add, view, and search for students; deactivate student profiles.
- **Course Management**: Create new courses and manage their active status.
- **Enrollment System**: Link students to courses with status tracking (Active/Completed/Cancelled).
- **Custom Error Handling**: Graceful handling of invalid inputs and missing records using custom exceptions.

## 🛠️ Tech Stack & Concepts
- **Language**: Java (JDK 17 or higher)
- **Architecture**: Layered (Entity-Service-UI)
- **OOP Principles**:
  - **Encapsulation**: Private fields with public getters/setters.
  - **Inheritance**: `Student` and `Trainer` classes extending a base `Person` class.
  - **Polymorphism**: Method overriding for specialized display names.
- **Collections**: `ArrayList` for dynamic data storage.

## 📂 Project Structure
```text
com.airtribe.learntrack
├── entity       # Data models (Student, Course, Enrollment, Person)
├── service      # Business logic and data manipulation
├── ui           # Main entry point and Console Menu
├── util         # ID Generation and Input validation
└── exception    # Custom exception classes


**How to run
Go to "LearnTrack/src/com/airtribe/learntrack/ui/Main.java
Right-click the Main.java file.
Select "Run 'Main.main()'".
The IDE handles all the javac and java commands for you in the background.