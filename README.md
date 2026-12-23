# PW1 Java Exercises

A collection of Java exercises and small console programs from the PW1 practical work series. The project is organized as an IntelliJ IDEA Java module and currently provides an interactive menu for the exercises in Ex1 and Ex2.

## Features

- Integer addition, maximum, minimum, GCD, and multiplication
- Array sum, minimum, search, reverse, and print operations
- Input validation and a repeatable console menu
- Additional exercise packages for conditional statements, a basic calculator, matrix multiplication, and linear array search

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

Choose an exercise number from the menu. Enter `0` to exit.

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
```

Compiled classes are written to `out/` during IntelliJ builds and are not part of the source workflow.
