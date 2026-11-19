# Java Preparation Repository

This repository contains Java learning materials organized by topic. All code is compiled and tested using Java 8+.

## Directory Structure

```
d:\HCl\
├── README.md                       # This file
├── basics/
│   └── Calculator.java             # Basic calculator (addition, subtraction, multiplication)
├── lambda/
│   ├── 16NOV.java                  # Lambda expressions with Predicate & Consumer
│   └── 17NOV.java                  # Lambda expressions with multiple functional interfaces
└── streams/
    ├── EmployeeMain.java           # Employee data processing (streams)
    ├── EmployeeStream.java         # Employee data processing (streams) - renamed from "employee stream"
    └── OrderStream.java            # Order processing with streams (grouping, sorting, aggregation)
```

## Topics Covered

### Basics (`basics/`)
- Simple arithmetic operations
- User input handling with `Scanner`

### Lambda Expressions (`lambda/`)
- Basic lambda expressions with functional interfaces
- Predicate for filtering conditions
- Consumer for accepting/simplifying output
- Multiple functional interfaces (GST, Discount, TotalBill, FinalAmount, etc.)

### Streams (`streams/`)
- Filtering and sorting collections
- Aggregation operations (min, max, sum, average)
- Grouping and counting with `Collectors`
- Employee and Order data processing examples

## How to Compile and Run

### Compile a single file
```bash
javac paths/to/File.java
```

### Run a Java program
```bash
java -cp . FileNameWithoutExtension
```

## File Organization Notes

- Files are organized by Java concept/topic
- Date-based files (16NOV, 17NOV, 18NOV) retained original names for reference
- `employee stream` was renamed to `EmployeeStream.java` (removed spaces for consistency)
- Duplicate employee stream examples merged under `streams/` folder
