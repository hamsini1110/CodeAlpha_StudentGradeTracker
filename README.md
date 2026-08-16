# CodeAlpha Student Grade Tracker

## Project Description

CodeAlpha Student Grade Tracker is a simple Java console application for adding, storing, searching, and reviewing student grades. It is designed as a beginner-friendly Core Java project that demonstrates object-oriented programming, `ArrayList` usage, input validation, and basic summary calculations.

## Features

- Add students with ID, name, number of subjects, and marks
- Prevent duplicate student IDs
- Store student records using `ArrayList<Student>`
- View all students in a table-like console format
- Search a student by ID
- Display class summary statistics
- Calculate each student's average, highest score, lowest score, and grade category
- Handle invalid input with validation and retry prompts

## Technologies Used

- Java
- Core Java
- OOP principles
- `Scanner`
- `ArrayList`

## Project Structure

```text
CodeAlpha_StudentGradeTracker/
├── src/
│   ├── Student.java
│   ├── GradeTracker.java
│   └── Main.java
├── README.md
└── .gitignore
```

## Java Version Required

Java 8 or later is recommended.

## How to Run the Project

1. Open the project folder in a terminal.
2. Compile the Java files:

```bash
javac src/*.java
```

3. Run the program:

```bash
java -cp src Main
```

## Example Usage

```text
========================================
       STUDENT GRADE TRACKER
========================================
1. Add Student
2. View All Students
3. Search Student
4. Display Class Summary
5. Exit
----------------------------------------
Enter your choice: 1
```

## File Overview

- `Student.java` stores one student's details and calculates average, highest score, lowest score, and grade category.
- `GradeTracker.java` manages the list of students and provides lookup and summary operations.
- `Main.java` provides the console menu, input validation, and user interaction flow.

## How the Requirements Are Satisfied

- Student input and management: implemented through the console menu in `Main.java`
- Average, highest, and lowest scores: implemented in `Student.java` and `GradeTracker.java`
- ArrayList usage: students and grades are stored using `ArrayList`
- Summary report: class summary is displayed from the tracker logic in `Main.java`
- Console interface: the entire program runs in the terminal with a menu-driven UI

## Future Enhancements

- Edit student records
- Delete student records
- Save data to a file
- Load data from a file
- Add subject names instead of only marks
- Sort students by name or average score

## Notes

- No external libraries are used.
- No database is required.
- No Maven or Gradle setup is needed.
