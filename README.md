# Assignment 1: Object-Oriented Student Management System

## A. Project Overview
This Java console program manages students and a course. It consists of three classes:
- **Student** stores data of one student and validates it.
- **Course** stores an array of Student objects and calculates statistics.
- **Main** is the driver program that creates objects and processes arrays.

The project uses data types, variables, conditions, loops, arrays, classes, constructors, encapsulation (private fields, getters and setters) and composition.

## B. Class Descriptions

### Student
- **Fields (private):** name, id, major, gpa, credits
- **Constructor:** takes name, id, major; sets gpa = 0.0 and credits = 0
- **Methods:** getters and setters with validation, addCredits(int c), updateGPA(double newGPA), isHonors() (GPA >= 3.5), toString()
- **Validation:** text fields cannot be empty, GPA must be between 0.0 and 4.0, credits cannot be negative.

### Course
- **Fields (private):** courseName, instructor, students[]
- **Constructor:** takes courseName, instructor and array size
- **Methods:** addStudent(Student s, int index), courseAverageGPA(), highestCreditStudent(), toString()
- **Composition:** a Course has an array of Student objects ("has-a" relationship). Invalid indexes throw IndexOutOfBoundsException.

### Main
Creates 5 students, sets GPAs and credits, creates a Course, and uses three static methods: getTopStudent, countHonors, totalCredits.

## C. How to Compile and Run
```bash
cd src
javac *.java
java Main
```

## D. Screenshots
![Program output](docs/screenshots/output.png)

## E. Reflection
## E. Reflection
In this assignment I learned how to create classes and objects in Java. I learned that data should be private and that getters and setters help to control it. I also learned how to use arrays and loops to work with many students. In addition, I learned the basics of Git and GitHub.
The hardest part for me was setting up Git and finding errors in the code. Encapsulation is useful because it protects data. For example, the program does not allow a GPA of 5.0. OOP makes the code clear and easy to change.