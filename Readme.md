# Java Programming Language

A collection of console-based Java exercises and mini-projects organized around the **Mesozoic Eden** dinosaur park theme. The repository progresses from basic input and calculations to loops, arrays, methods, classes, inheritance, and interactive park-management applications.

## Highlights

- Java console applications with `Scanner`-based input
- Introductory exercises covering variables, arithmetic, conditions, loops, arrays, and methods
- Object-oriented examples using classes, constructors, encapsulation, inheritance, and polymorphism
- Dinosaur park assistants and managers for visitors, employees, enclosures, tickets, and park status
- Small standalone projects for a number guessing game and temperature conversion

## Project Structure

```text
src/
├── dino/about/the/       # Chapter 2 data types and basic input/output exercises
├── chapter3/             # Variables, averages, arithmetic, and conditions
├── chapter4/             # switch statements, boolean logic, and park employee roles
├── chapter5/             # Loops, counters, and user validation
├── chapter6/             # Arrays, sorting, multidimensional arrays, and data collection
├── chapter7/             # Methods and the interactive Mesozoic Eden assistant
├── chapter8/             # Classes, arrays of objects, enclosures, and park data management
├── chapter9/             # Full console-based park manager with inheritance and polymorphism
└── mini_projects/        # Number guessing and temperature conversion programs
```

## Main Applications

### Chapter 9: Mesozoic Eden Park Manager

The most complete project in the repository. It includes:

- Add, search, list, and remove dinosaurs
- Separate herbivore and carnivore dinosaur types
- Add, search, list, and remove employees
- Park Ranger, Janitor, and Veterinarian roles
- Ticket and park-status menus
- Sample dinosaurs and employees loaded at startup
- Input validation and capacity limits

Run:

```powershell
javac -d out src\chapter9\Main.java
java -cp out chapter9.Main
```

### Chapter 8: Park Object Model

Demonstrates objects and data structures for dinosaurs, employees, food, tickets, enclosures, and park operations.

```powershell
javac -d out src\chapter8\project_ch8.java
java -cp out chapter8.project_ch8
```

The chapter 8 summary also contains a smaller equivalent example:

```powershell
javac -d out src\chapter8\summary_ch8.java
java -cp out chapter8.summary_ch8
```

### Chapter 7: Mesozoic Eden Assistant

An interactive menu for adding dinosaurs and guests, checking park hours and visitor counts, and managing staff.

```powershell
javac -d out src\chapter7\the_biggest_YET_project_chapter7.java
java -cp out chapter7.the_biggest_YET_project_chapter7
```

## Mini-Projects

### Number Guessing Game

Generates a random answer and reports whether each guess is too high or too low.

```powershell
java src\mini_projects\numbergame.java
```

### Temperature Converter

Converts a temperature from Fahrenheit to Celsius or from Celsius to Fahrenheit.

```powershell
java src\mini_projects\temprature.java
```

## Running the Chapter Exercises

Open the project in IntelliJ IDEA and run the `main` method in any exercise file.

From PowerShell, examples include:

```powershell
javac -d out src\chapter6\exercise_summary.java
java -cp out chapter6.exercise_summary
```

```powershell
javac -d out src\chapter6\project_chapter6.java
java -cp out chapter6.project_chapter6
```

Each package has a direct class name matching its filename. For example:

| Topic | Entry class |
|---|---|
| Chapter 2 | `dino.about.the.ex678_chapter2` |
| Chapter 3 project | `chapter3.dino_project` |
| Chapter 4 project | `chapter4.project_chapter4` |
| Chapter 6 project | `chapter6.project_chapter6` |
| Chapter 7 project | `chapter7.the_biggest_YET_project_chapter7` |
| Chapter 8 project | `chapter8.project_ch8` |
| Chapter 9 manager | `chapter9.Main` |

The chapter 5 project file is currently a placeholder; the related `exercise_summary` class contains the available loop exercises.

## Requirements

- JDK 25 or newer is recommended because some files use Java's implicit class/instance main syntax and the `IO` API
- IntelliJ IDEA project SDK configured in this repository: OpenJDK 27
- No external libraries or build tool are required

## IntelliJ IDEA Setup

1. Open the repository folder in IntelliJ IDEA.
2. Confirm that `src` is marked as the Sources Root.
3. Select an installed JDK in **Project Structure > Project Settings > Project**.
4. Choose a Java file and run its `main` method or `void main()` entry point.

The IntelliJ module is stored in `java-programming-language.iml`, and generated output is written to `out/`.
