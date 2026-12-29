# Java Practice Projects

A collection of beginner-level Java console programs created while practising programming fundamentals and object-oriented programming.

## Topics covered

The source files currently include exercises involving:

- Basic input and output
- Conditional statements and switch cases
- Loops and number-based calculations
- Arrays and simple calculations
- Matrix operations, including transpose
- Student marks, percentage, and grade calculation
- Expense calculation
- Simple interest calculations
- A console-based bank exercise

## Selected programs

| File | Practice focus |
|---|---|
| `StudentGrade.java` | Input marks, calculate percentage, and assign a grade |
| `ExpenseCalculator.java` | Store expense names and amounts and calculate totals |
| `MatrixTranspose.java` | Work with two-dimensional arrays |
| `PRPBank.java` | Console-based banking exercise and input validation |
| `InterestRate.java` | Interest-related calculations |
| `EvenSquare.java` | Conditional logic and number operations |
| `PositiveNegativeNeutral.java` | Conditional statements |
| `PositiveCubeNegativeSquare.java` | Conditional expressions and arithmetic |

## Requirements

- Java Development Kit (JDK 11 or later recommended)
- An IDE such as IntelliJ IDEA, Eclipse, or Visual Studio Code with Java extensions, or the Java command-line tools

## How to run

The source files use more than one Java package declaration (including `mandip` and `learning`). Open the repository as a Java project in your IDE and keep each source file in a folder matching its declared package.

For a command-line workflow, compile and run a file from the project root using its package-qualified class name and the matching output directory. For example, after compiling a correctly arranged `learning` package:

```bash
javac -d out path/to/learning/ExpenseCalculator.java
java -cp out learning.ExpenseCalculator
```

The exact source path depends on how you arrange the package folders locally.

## Learning goals

- Write and understand Java syntax without relying on generated code.
- Practise breaking a problem into inputs, processing, and outputs.
- Improve confidence with loops, conditions, arrays, methods, and classes.
- Build a foundation for object-oriented programming and data structures and algorithms.

## Next improvements

- Organise all source files into consistent package folders.
- Add sample input/output for each exercise.
- Add validation and edge-case handling.
- Add unit tests as the exercises become more structured.
- Add more OOP, Collections Framework, and DSA examples.

---

A learning repository that grows with consistent Java practice.
