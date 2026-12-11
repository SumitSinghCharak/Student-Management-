# Student Management System (Core Java)

## Project Overview
A console-based **Student Management System** built using Core Java (Java 17). This application allows users to manage student records, calculate academic results, and persist data locally in a CSV file without relying on external frameworks or databases.

## Objectives
- Demonstrate strong fundamentals in Core Java programming.
- Apply Object-Oriented Programming (OOP) principles in a clean, modular architecture.
- Practice Java Collections (`ArrayList`), Exception Handling (`try-catch`), and File I/O (`BufferedReader` / `BufferedWriter`).

## Technologies Used
- **Language:** Java (Java 17)
- **Collections:** `ArrayList`
- **Exception Handling:** `try-catch`, `try-with-resources`
- **Storage:** Local CSV file (`data/students.csv`)
- **IDE:** VS Code / IntelliJ IDEA

## Features
1. **Add Student:** Enter ID, name, age, email, course, and marks with input validation and duplicate ID prevention.
2. **View All Students:** Display all student records in a formatted console table.
3. **Search Student:** Find a student by their unique ID.
4. **Update Student:** Modify existing student details.
5. **Delete Student:** Remove a student record by ID.
6. **Calculate Results:** Compute class average marks, identify the top scorer, and assign letter grades (`A+`, `A`, `B`, `C`, `D`, `F`).
7. **Data Persistence:** Automatically loads records from `data/students.csv` on startup and saves every change.

## OOP Concepts Implemented
- **Encapsulation:** Private fields in `Person` and `Student` accessed via public getters and setters.
- **Inheritance:** `Student` extends `Person` to inherit common attributes (`name`, `age`, `email`).
- **Polymorphism:** `Student` overrides `getRole()` and `toString()` from `Person` / `Object`.
- **Abstraction & Modularity:** Separated responsibilities across `Student` (model), `StudentService` (business logic), `FileHandler` (persistence), and `Main` (UI).

## Project Structure
```text
StudentManagementSystem/
├── src/
│   ├── Main.java
│   ├── Student.java
│   ├── StudentService.java
│   └── FileHandler.java
├── data/
│   └── students.csv
├── README.md
└── .gitignore
```

## Installation and Execution Instructions

1. Open a terminal and navigate to the project root directory:
   ```bash
   cd StudentManagementSystem
   ```

2. Compile the Java source files into an `out` directory:
   ```bash
   javac -d out src/*.java
   ```

3. Run the application:
   ```bash
   java -cp out Main
   ```

## Sample Output
```text
==========================================
   Welcome to Student Management System   
==========================================

--- Main Menu ---
1. Add Student
2. View All Students
3. Search Student by ID
4. Update Student
5. Delete Student
6. Calculate Results
7. Exit
Enter your choice (1-7): 2

--- All Students ---
ID     Name                 Age   Email                     Course          Marks    Grade 
-----------------------------------------------------------------------------------------
101    Aarav Sharma         20    aarav.sharma@example.com  B.Tech IT       88.50    A     
102    Priya Patel          21    priya.patel@example.com   B.Tech CSE      92.00    A+    
```

## Test Cases
| Test Case | Action | Expected Result |
| :--- | :--- | :--- |
| TC-01 | Add student with valid details | Student added and saved to `students.csv` |
| TC-02 | Add student with duplicate ID | Error message shown; duplicate rejected |
| TC-03 | Add student with invalid age/marks | Validation prompt repeats until valid |
| TC-04 | View all students | Formatted table displays all records |
| TC-05 | Search by existing ID | Displays matching student details |
| TC-06 | Search by non-existent ID | Displays "No student found" message |
| TC-07 | Update existing student | Details updated in memory and CSV |
| TC-08 | Delete student by ID | Record removed from memory and CSV |
| TC-09 | Calculate results | Displays average marks, top scorer, and grades |
| TC-10 | Restart application | Previously saved/updated records persist |
