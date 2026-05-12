# Student Grade Manager — Java Console Project

A simple console-based student grade management system built in Java.
This project was made as a college Java course assignment, covering all 7 chapters of the course.

---

## Project Structure

```
StudentGradeManager/
├── Student.java      # The Student class (OOP)
└── Main.java         # Main program (menu + all features)
```

---

## How to Compile and Run

Make sure you have Java installed, then open your terminal in the project folder and run:

```bash
# Step 1 - Compile
javac Student.java Main.java

# Step 2 - Run
java Main
```

---

## Features

| #  | Feature              | Description                                      |
|----|----------------------|--------------------------------------------------|
| 1  | Add Student          | Register a new student with a name and unique ID |
| 2  | Add Grade            | Add a subject grade (0–100) to a student         |
| 3  | Display All Students | Show a full report card for every student        |
| 4  | Search Student       | Search by ID or by name                          |
| 5  | Remove Student       | Delete a student from the system                 |
| 6  | Top Student          | Show the student with the highest average        |
| 7  | Class Statistics     | Show total, passing, failing count, and average  |
| 0  | Exit                 | Quit the program                                 |

---

## Sample Output

```
============================================
       STUDENT GRADE MANAGER SYSTEM
============================================

============ MAIN MENU ============
  1. Add Student
  2. Add Grade to Student
  3. Display All Students
  4. Search Student
  5. Remove Student
  6. Show Top Student
  7. Show Class Statistics
  0. Exit
===================================
Enter your choice: 3

========== ALL STUDENTS ==========
  --------------------------------------------------
  Name    : Ahmed  (ID: 101)
  Grades  : 85.5  90.0  78.0
  Average : 84.50
  Grade   : B
  Status  : PASS
  --------------------------------------------------
  --------------------------------------------------
  Name    : Sara  (ID: 102)
  Grades  : 55.0  60.0
  Average : 57.50
  Grade   : F
  Status  : FAIL
  --------------------------------------------------
```

---

## Grading Scale

| Average     | Letter Grade |
|-------------|--------------|
| 90 – 100    | A            |
| 80 – 89     | B            |
| 70 – 79     | C            |
| 60 – 69     | D            |
| Below 60    | F (Fail)     |

---

## Course Chapters Coverage

| Chapter | Topic                        | Where it's used in the project                              |
|---------|------------------------------|-------------------------------------------------------------|
| Ch. 1   | Introduction to Java         | Program structure, `main()` method, `import` statement      |
| Ch. 2   | Data Types & Operators       | `String`, `int`, `double`, `boolean`, `+=`, `>=`, `/`       |
| Ch. 3   | Decision Making & Loops      | `if/else`, `switch`, `while` menu loop, `for` array loops   |
| Ch. 4   | Methods                      | `addStudent()`, `addGrade()`, `showStats()`, `findById()`   |
| Ch. 5   | Arrays                       | `Student[] students` to store all students, `double[] grades` inside each student |
| Ch. 6   | OOP Concepts                 | `Student` class with private fields, constructor, getters, and methods |
| Ch. 7   | Exception Handling           | `try/catch NumberFormatException` to safely handle bad user input |

---

## Limitations

- Maximum 50 students can be registered at a time.
- Each student can have a maximum of 10 subject grades.
- Data is not saved between runs (no file storage).

---

## Requirements

- Java 8 or higher
