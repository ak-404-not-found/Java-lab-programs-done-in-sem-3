# Object Oriented Programming Concepts Using Java: Lab Cycle 2026

Lab programs for **S3 CSE**, Department of Computer Science & Engineering,
Rajagiri School of Engineering and Technology (Autonomous).

**Name:** YOUR NAME
**Roll No:** YOUR ROLL NUMBER
**Batch:** S3 CS (Alpha / Beta / Gamma / Delta)

---

## Repository Structure

Each day of the lab has its own folder containing the Java programs for that day.

```
java-labs/
├── day1/
├── day2/
├── day3/
├── day4-5/
├── day6/
├── day7/
├── day8/
├── day9/
├── day10/
└── README.md
```

---

## Programs

### (A) Data types, operators, control statements, arrays, searching and sorting

| Day | No. | Program |
|-----|-----|---------|
| 1 | 1 | Read the age of a citizen and determine the category of voter using an else-if ladder |
| 1 | 2 | Check whether an integer is a palindrome using a loop |
| 1 | 3 | Menu-driven utility using a do-while loop (square, cube, even/odd, exit) |
| 2 | 4 | Library Book ID manager: linear search, bubble sort, missing IDs in a range, total book count |
| 2 | 5 | Matrix operations: display, difference, product, transpose of product, row sums of product |

### (B) Object-oriented programming: constructors, inheritance, overloading, overriding, polymorphism

| Day | No. | Program |
|-----|-----|---------|
| 3 | 6 | `Student` class with default and parameterized constructors (constructor overloading), add details, update CGPA, display |
| 3 | 7 | Vehicle hierarchy: `Vehicle` base class with `Car` and `Bike` subclasses, using `super` |
| 4-5 | 8 | University member hierarchy: abstract `Person`; `Student`, `Faculty`, `ResearchScholar`; `PGStudent` and `AssistantProfessor` (multi-level inheritance); overloaded `assignProject()`; runtime polymorphism |

### (C) File handling and input/output

| Day | No. | Program |
|-----|-----|---------|
| 6 | 9 | Read integers from a file, find Armstrong numbers, copy them to another file, display the count |
| 6 | 10 | File compression using Run Length Encoding (RLE) with original size, compressed size and compression ratio |

### (D) Exception handling and multithreading

| Day | No. | Program |
|-----|-----|---------|
| 7 | 11 | Railway Reservation System: book, cancel, check availability, view details; seat data stored in files; custom exceptions; `finally` block |
| 8 | 12 | Producer-Consumer with a shared `Inventory` class and `synchronized` methods |

### (E) GUI, event handling and database support

| Day | No. | Program |
|-----|-----|---------|
| 9 | 13 | GUI calculator for Simple Interest, Compound Interest and EMI, with input validation |
| 9 | 14 | GUI Armstrong checker; shows the factorial if the number is not Armstrong |
| 10 | 15 | Library database using JDBC: sort by title, search by Book ID (GUI), filter by category and author, delete by year, count per category |

---

## How to Compile and Run

Make sure the JDK is installed (check with `java -version`).

```bash
cd day1
javac Filename.java
java Filename
```

Replace `Filename` with the name of the class containing `main()`.

For programs with multiple files, compile them all together:

```bash
javac *.java
java Main
```

### Notes for specific days

- **Day 6 (file handling):** keep the input text files in the same folder you run the program from.
- **Day 10 (JDBC):** needs a database and its JDBC driver (for example the MySQL Connector/J `.jar`) on the classpath. Update the connection URL, username and password in the code before running.

---

## Tools Used

- Java (JDK)
- IDE / Editor: YOUR EDITOR (IntelliJ / Eclipse / VS Code / NetBeans)
- Git and GitHub for version control

---

## Course Details

- **Course:** Object Oriented Programming Concepts Using Java
- **Semester:** S3 CSE
- **Lab Cycle:** 2026
- **Institution:** Rajagiri School of Engineering and Technology (Autonomous)
