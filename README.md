# Java Fundamentals

This repository contains laboratory exercises and projects developed during the 3rd-semester Java Fundamentals course. The tasks demonstrate core Java concepts, including strict type parsing, exception handling, string manipulation, and object-oriented design principles.

## Repository Structure

### 📁 [Task 01 - Quadratic Equation](./Task-01-Quadratic-Equation)
A command-line utility that calculates the roots of a quadratic equation (ax^2 + bx + c = 0).
* **Command-line parsing**: Reads coefficients directly from the invocation arguments.
* **Exception Handling**: Safely catches `NumberFormatException` to validate integer inputs before processing.
* **Edge Case Management**: Includes conditional logic to handle scenarios where a = 0 (linear equations or infinite/no solutions) and calculates the delta for real roots extraction.

### 📁 [Task 02 - String Operations](./Task-02-String-Operations)
A program designed to safely manipulate strings based on index parameters provided via the command line.
* **Substring Extraction**: Extracts a specific section of a string from an inclusive start index to an exclusive end index, and reconstructs the remaining string without the extracted part.
* **Strict Input Validation**: Implements extensive bounds checking to prevent negative indices, inverted bounds (b <= a), or out-of-bounds exceptions relative to the string length.

### 📁 [Task 03 - Loops](./Task-03-Loops)
A console-based number guessing game where the user attempts to find a randomly generated integer between 0 and 100.
* **Random Generation**: Utilizes `java.util.Random` to determine the target number.
* **Input Validation**: Uses `java.util.Scanner` with `hasNextInt()` to elegantly handle invalid non-integer inputs without crashing the program.
* **Game Loop**: Features a main `do-while` loop for replayability and an inner `while` loop for continuous guessing with higher/lower feedback.

### 📁 [Task 04 - Regular Expressions](./Task-04-Regular-Expressions)
A utility that validates arithmetic expressions by checking character validity and parenthesis nesting.
* **Character Validation**: Uses `java.util.regex` to ensure the string contains only valid numbers, mathematical operators, and parentheses.
* **Parenthesis Matching**: Implements an algorithmic depth-counting method (`isBalanced`) to verify arbitrarily nested parentheses, addressing the theoretical limitation of regular expressions for recursive structures.

### 📁 [Task 05 - Shopping List Manager](./Task-05-Shopping-List)
A comprehensive, console-based application to manage categorized shopping lists, utilizing the `java.nio` package for file I/O operations.
* **Object-Oriented Design**: Strictly separates concerns across multiple classes (e.g., `CatalogLoader` for parsing, `ConsoleInput` for UI/validation, `ProductCatalog` for data modeling).
* **Custom Exceptions**: Implements a domain-specific `CatalogFormatException` to handle malformed rows or missing data during CSV parsing.
* **File Operations**: Utilizes `java.nio.file.Files` to safely read predefined catalogs (`catalog.csv`) and export the user's active shopping list (`shopping_list.csv`).
* **Collections Framework**: Employs `LinkedHashMap` and `ArrayList` to maintain insertion order of categories and products dynamically.

### 📁 [Task 06 - Collections Framework](./Task-06-Collections-Framework)
An object-oriented telephone directory application demonstrating sorted collections, custom comparators, and clean domain modeling.
* **Inheritance & Domain Modeling**: Defines an abstract `TelephoneEntry` base class extended by `Person` and `Company`, supported by immutable value objects (`Address`, `TelephoneNumber`) and a centralized `Validation` utility.
* **Natural Ordering (`Comparable`)**: Implements `Comparable<TelephoneNumber>` along with `equals` and `hashCode` to sort entries lexicographically by country code and local number.
* **Sorted Map & Iteration**: Uses `TreeMap<TelephoneNumber, TelephoneEntry>` inside `TelephoneDirectory` to maintain sorted entries and exposes an unmodifiable `Iterator` for safe traversal in `DirectoryPrinter`.
* **Duplicate Prevention**: Throws a custom `DuplicateTelephoneNumberException` when attempting to register an already existing phone number, preventing silent overwrites.

### 📁 [Task 07 - Exceptions](./Task-07-Exceptions)
A command-line vector addition application demonstrating custom checked exceptions, decoupled error reporting, and resilient input parsing.
* **Custom Checked Exception (`DifferentVectorsLengthsException`)**: Encapsulates an immutable snapshot of all vector lengths (`List.copyOf`) when a dimension mismatch occurs, allowing the catching layer (`VectorsApp`) to format diagnostic messages using `OrdinalNames` without accessing internal state from `VectorSum`.
* **Fault-Tolerant Parsing (`LineParser`)**: Splits comma-separated user input and ignores non-numeric tokens while preserving valid floating-point elements inside an immutable `NumberVector`.
* **Separation of Concerns**: Splits input acquisition (`GetData`), arithmetic validation (`VectorSum`), console output (`ResultPrinter`), and retry-loop control flow (`VectorsApp`) into dedicated classes.

---

## Compilation & Execution
Navigate to the specific task directory and use the standard Java compiler (`javac`) and runtime (`java`). For example:

```bash
javac *.java
java VectorsApp 3
