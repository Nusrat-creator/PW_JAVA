# Java Practical Works

A collection of Java exercises for PW1, PW2, and PW3. The project is organized as an IntelliJ IDEA Java module.

## Features

### PW1

- Integer addition, maximum, minimum, GCD, and multiplication
- Array sum, minimum, search, reverse, and print operations
- Input validation and a repeatable console menu
- Additional exercise packages for conditional statements, a basic calculator, matrix multiplication, and linear array search

### PW2

- Integer stack implementation with `push`, `pop`, `peek`, and `isEmpty` operations
- 2D point representation and point-to-point Euclidean distance
- Barycenter calculation for an array of points
- Segment length calculated from its start and end points

### PW3

- String filters for lower-case, upper-case, prefix, and suffix transformations
- Arithmetic expressions for variables, addition, multiplication, division, and subtraction
- Dynamic expression evaluation: variable values can be updated after the expression is created

## Requirements

- JDK 17 or later
- IntelliJ IDEA (optional, for the included project configuration)

## Run the application

Open the project in IntelliJ IDEA and run `PW1.Main`. The main class is located at:

```text
src/PW1/Main.java
```

You can also compile and run it from the repository root with JDK 17+:

```powershell
$javaFiles = Get-ChildItem -Path src -Filter *.java -Recurse | Select-Object -ExpandProperty FullName
javac -encoding UTF-8 -d out $javaFiles
java -cp out PW1.Main
```

Choose an exercise number from the PW1 menu. Enter `0` to exit.

PW2 and PW3 do not use the PW1 menu. Run their entry points directly:

```powershell
# PW2 point example
java -cp out 'PW2.Point$Main'

# PW3 arithmetic expression example
java -cp out PW3.Ex2.Main
```

The PW3 string filter classes and PW2 `MyStack` class can be exercised from your own Java code or tests.

## Exercise menu

| Choice | Exercise |
|---|---|
| 1 | Add two integers |
| 2 | Find the maximum of two integers |
| 3 | Find the minimum of three integers |
| 4 | Find the GCD of two positive integers |
| 5 | Multiply two integers |
| 6 | Sum an array |
| 7 | Find the minimum value in an array |
| 8 | Find the index of a value in an array |
| 9 | Reverse an array |
| 10 | Print an array |
| 0 | Exit |

## Project layout

```text
src/
  PW1/
    Main.java              Interactive menu entry point
    Ex1/                   Arithmetic exercises
    Ex2/                   Array exercises
    Ex3/                   Conditional statements
    Ex4/                   Basic calculator
    Ex5/Product/           Matrix multiplication
    Ex6/                   Linear array search
  PW2/
    MyStack.java           Integer stack wrapper
    Point.java             Point, segment, and barycenter exercises
  PW3/
    Ex1/
      StringFilter.java    String filter interface and implementations
    Ex2/
      ArithmeticExpression.java
                             Arithmetic expression interface and implementations
```

Compiled classes are written to `out/` during IntelliJ builds and are not part of the source workflow.
