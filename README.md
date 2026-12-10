# Java Core Programming and DSA Toolkit

A clean, modular, menu-driven **Java 17** console application built with **Maven** and **JUnit 5** that demonstrates practical mastery of Core Java fundamentals, Object-Oriented Programming (OOP), custom Data Structures implemented from scratch, classic Algorithms, input validation, file handling, and unit/integration testing.

---

## Table of Contents

1. [Project Objectives](#project-objectives)
2. [Features](#features)
3. [Technology Stack](#technology-stack)
4. [Project Architecture](#project-architecture)
5. [Folder Structure](#folder-structure)
6. [Installation Instructions](#installation-instructions)
7. [How to Compile and Run](#how-to-compile-and-run)
8. [Sample Input and Output](#sample-input-and-output)
9. [Explanation of Implemented Algorithms](#explanation-of-implemented-algorithms)
10. [Time and Space Complexity Table](#time-and-space-complexity-table)
11. [Testing Instructions](#testing-instructions)
12. [Future Improvements](#future-improvements)

---

## Project Objectives

- Demonstrate clean, idiomatic **Java 17** development (records, enhanced switch expressions, generics, Java NIO.2 file I/O, and exception handling).
- Showcase real-world **Object-Oriented Design** using a cohesive Banking & Payment Processing domain model.
- Implement core **Data Structures from scratch** without wrapping `java.util` equivalents, covering insertion, deletion, search, resizing/rehashing, and traversals.
- Implement **Searching, Sorting, Recursion, String, and Mathematical Algorithms** with runtime metric tracking (comparisons, swaps/writes, elapsed time) and Big-O complexity documentation.
- Apply **SOLID principles** and modular package boundaries so core logic remains pure, decoupled from console I/O, and thoroughly unit-tested with **JUnit 5**.

---

## Features

### 1. Core Java Examples
- Primitive data types, widening/narrowing type casting, wrapper limits, `final` constants, and `var` type inference
- Enhanced `switch` expressions, `if-else`, `for`, enhanced `for-each`, `while`, and `continue`
- Method overloading (`calculateArea(...)`), varargs (`calculateVarargsAverage(...)`), and recursion basics
- 1D array statistics, 2D matrix transpose, and `String` immutability vs `StringBuilder` mutability
- Checked/unchecked exception handling (`try-catch-finally`, exception chaining, and custom `InvalidToolkitInputException`)
- Java NIO.2 file handling (`BufferedWriter`/`BufferedReader` with `try-with-resources`, append, read, word/line/byte stats, delete)
- Resilient `Scanner` input wrapper (`InputReader`) preventing newline traps and malformed input crashes

### 2. Object-Oriented Programming (Banking & Payment Domain)
- **Abstraction & Encapsulation**: `abstract class BankAccount` hides `balance` and exposes an unmodifiable transaction history view
- **Inheritance & Overriding**: `SavingsAccount` (minimum balance + 4.5% interest) and `CheckingAccount` (overdraft limit + 0% interest) extend `BankAccount` via `super(...)`
- **Method Overloading & Constructor Chaining**: Overloaded `deposit(double)` and `deposit(double, String)` plus `this(...)` / `super(...)` constructor chaining
- **Interfaces & Polymorphism**: `PaymentProcessor` (with `static` validation & `default` method) and `Auditable` implemented by `CreditCardPayment`, `UpiPayment`, and `BankTransferPayment`
- **Custom Checked Exception**: `InsufficientFundsException` carrying requested amount and available limit

### 3. Custom Data Structures (From Scratch)
- **Array Operations** (`ArrayToolkit`): Insert, delete by index/value, linear lookup, reverse, left/right rotation (three-reversal algorithm), min/max/second-largest, merge sorted arrays
- **Singly Linked List** (`SinglyLinkedList<T>`): O(1) head/tail insertion, positional insert/delete, value delete, search, iterative in-place reversal, Floyd's slow/fast middle lookup
- **Doubly Linked List** (`DoublyLinkedList<T>`): Bidirectional O(1) end operations, forward & backward traversal, index lookup from closer end
- **Stack** (`CustomStack<T>`): Dynamically resizing array LIFO stack + Balanced Brackets Checker application (`{ [ ( ) ] }`)
- **Queue** (`CustomQueue<T>`): Dynamically resizing circular array buffer FIFO queue
- **HashMap** (`CustomHashMap<K, V>`): Separate chaining with `null` key/value support, automatic load-factor (`0.75`) rehashing, and bucket collision inspector
- **Binary Search Tree** (`BinarySearchTree<T>`): Insert, search, 3-case delete (leaf, 1 child, 2 children via inorder successor), min/max, height, ASCII tree visualization, and 4 traversals (Inorder, Preorder, Postorder, Level-Order BFS using `CustomQueue`)

### 4. Algorithms & String Operations
- **Searching**: Linear Search, Iterative Binary Search, Recursive Binary Search (overflow-safe `low + (high - low) / 2`), and comparison counter
- **Sorting**: Optimized Bubble Sort, Selection Sort, Insertion Sort, Merge Sort, Quick Sort (median-of-three pivot), plus a live 5-algorithm benchmark mode
- **Strings**: Reverse, exact & normalized Palindrome check, Anagram check, Character Frequency map, First Non-Repeating Character, Duplicate Removal, Title Case, and Text Analytics
- **Recursion & Math**: Factorial, Fibonacci (Naive O(2^n) vs Memoized O(n)), Binary Exponentiation, Tower of Hanoi, Prime Check (`6k +/- 1`), Sieve of Eratosthenes, Euclidean GCD/LCM, Prime Factorization, Armstrong Number, and Palindrome Number

---

## Technology Stack

| Component | Technology |
|---|---|
| Language | Java 17 (LTS) |
| Build Tool | Apache Maven 3.8+ |
| Testing Framework | JUnit 5 (Jupiter 5.10.2) |
| Standard Libraries | Java Collections Framework, `java.nio.file`, `java.util.Scanner` |
| Version Control | Git & GitHub |

---

## Project Architecture

The application follows clean layered separation:

1. **Presentation / CLI Layer (`com.portfolio.menu`, `com.portfolio.utilities`)**:
   - `ToolkitApplication` dispatches menu options to `MenuHandler` implementations (Strategy pattern / Open-Closed Principle).
   - `InputReader` isolates `Scanner` parsing and error recovery; `ConsolePrinter` handles consistent formatting and complexity tables.
2. **Domain & Algorithm Layer (`com.portfolio.core`, `com.portfolio.oops`, `com.portfolio.datastructures`, `com.portfolio.algorithms`)**:
   - Pure Java classes without `Scanner` or `System.out` dependencies.
   - Deterministic methods return records/collections or throw descriptive exceptions, making every module straightforward to unit-test.

---

## Folder Structure

```text
Java-Programming-and-DSA/
├── pom.xml
├── .gitignore
├── README.md
└── src/
    ├── main/
    │   └── java/
    │       └── com/
    │           └── portfolio/
    │               ├── Main.java
    │               ├── core/
    │               │   ├── CoreJavaDemos.java
    │               │   ├── FileHandlingService.java
    │               │   └── InvalidToolkitInputException.java
    │               ├── oops/
    │               │   ├── Auditable.java
    │               │   ├── BankAccount.java
    │               │   ├── BankTransferPayment.java
    │               │   ├── CheckingAccount.java
    │               │   ├── CreditCardPayment.java
    │               │   ├── InsufficientFundsException.java
    │               │   ├── OopDemoService.java
    │               │   ├── PaymentProcessor.java
    │               │   ├── SavingsAccount.java
    │               │   └── UpiPayment.java
    │               ├── datastructures/
    │               │   ├── ArrayToolkit.java
    │               │   ├── BinarySearchTree.java
    │               │   ├── CustomHashMap.java
    │               │   ├── CustomQueue.java
    │               │   ├── CustomStack.java
    │               │   ├── DoublyLinkedList.java
    │               │   └── SinglyLinkedList.java
    │               ├── algorithms/
    │               │   ├── AlgorithmMetadata.java
    │               │   ├── MathAlgorithms.java
    │               │   ├── RecursionAlgorithms.java
    │               │   ├── SearchAlgorithms.java
    │               │   ├── SortAlgorithms.java
    │               │   └── StringAlgorithms.java
    │               ├── utilities/
    │               │   ├── ConsolePrinter.java
    │               │   └── InputReader.java
    │               └── menu/
    │                   ├── CoreJavaMenu.java
    │                   ├── DataStructuresMenu.java
    │                   ├── MenuHandler.java
    │                   ├── OopMenu.java
    │                   ├── RecursionMathMenu.java
    │                   ├── SearchingMenu.java
    │                   ├── SortingMenu.java
    │                   ├── StringMenu.java
    │                   └── ToolkitApplication.java
    └── test/
        └── java/
            └── com/
                └── portfolio/
                    ├── algorithms/
                    │   ├── MathAlgorithmsTest.java
                    │   ├── RecursionAlgorithmsTest.java
                    │   ├── SearchAlgorithmsTest.java
                    │   ├── SortAlgorithmsTest.java
                    │   └── StringAlgorithmsTest.java
                    ├── core/
                    │   └── CoreJavaAndFileHandlingTest.java
                    ├── datastructures/
                    │   ├── ArrayToolkitTest.java
                    │   ├── BinarySearchTreeTest.java
                    │   ├── CustomHashMapTest.java
                    │   ├── CustomQueueTest.java
                    │   ├── CustomStackTest.java
                    │   ├── DoublyLinkedListTest.java
                    │   └── SinglyLinkedListTest.java
                    ├── menu/
                    │   └── ToolkitApplicationIntegrationTest.java
                    ├── oops/
                    │   └── BankingOopTest.java
                    └── utilities/
                        └── InputReaderTest.java
```

---

## Installation Instructions

1. **Install Java 17 or higher**:
   - Verify with: `java -version` and `javac -version`
2. **Install Apache Maven 3.8+**:
   - Verify with: `mvn -version`
3. **Clone the repository**:
   ```bash
   git clone https://github.com/lakshya0052005/Java-Programming-and-DSA.git
   cd Java-Programming-and-DSA
   ```

---

## How to Compile and Run

### Option 1: Using Maven (Recommended)
```bash
mvn clean compile
mvn exec:java
```

### Option 2: Build Executable JAR and Run with `java`
```bash
mvn clean package
java -jar target/java-core-and-dsa-toolkit-1.0.0.jar
```

### Option 3: Plain `javac` / `java` (Without Maven Dependencies for Main App)
```bash
javac -d out --release 17 src/main/java/com/portfolio/Main.java src/main/java/com/portfolio/*/*.java
java -cp out com.portfolio.Main
```

---

## Sample Input and Output

```text
==========================================================================
  JAVA CORE PROGRAMMING AND DSA TOOLKIT
  Interactive Java 17 Portfolio | Core Java, OOP, Data Structures & Algorithms
==========================================================================

--------------------------------------------------------------------------
  MAIN MENU
--------------------------------------------------------------------------
  1. Core Java Examples
  2. OOP Demonstrations
  3. Data Structures
  4. Searching Algorithms
  5. Sorting Algorithms
  6. String Operations
  7. Recursion & Mathematical Problems
  8. Exit Application
--------------------------------------------------------------------------
Choose a section (1-8): 5

Select an option: 6
Enter integers to benchmark all 5 sorts: 64 34 25 12 22 11 90

  Input array: [64, 34, 25, 12, 22, 11, 90]

  Algorithm          Comparisons    Writes/Swaps    Time (ms)
  --------------------------------------------------------------
  Bubble Sort        21             14              0.4835
  Selection Sort     21             4               0.0109
  Insertion Sort     16             20              0.0083
  Merge Sort         13             20              0.0185
  Quick Sort         12             10              0.0134

  Sorted Output: [11, 12, 22, 25, 34, 64, 90]
```

---

## Explanation of Implemented Algorithms

- **Linear Search**: Scans each element from index `0` to `n - 1`. Works on unsorted arrays.
- **Binary Search (Iterative & Recursive)**: Repeatedly compares the target against the midpoint `low + (high - low) / 2` of a sorted array, discarding half the remaining elements per step.
- **Bubble Sort**: Swaps adjacent out-of-order elements; exits early if an entire pass produces no swaps.
- **Selection Sort**: Finds the smallest element in the unsorted suffix and swaps it into place, performing at most `n - 1` swaps.
- **Insertion Sort**: Shifts elements in a growing sorted prefix to insert the next element; very fast on nearly sorted inputs.
- **Merge Sort**: Recursively splits the array in half and merges sorted halves stably in guaranteed `O(n log n)` time.
- **Quick Sort**: Uses median-of-three pivot selection and partitions smaller elements left and larger elements right in place.
- **Fibonacci (Naive vs Memoized)**: Contrasts exponential redundant subproblem recomputation `O(2^n)` with top-down memoization `O(n)`.
- **Binary Exponentiation**: Computes `base^exp` in `O(log |exp|)` by squaring half-powers.
- **Sieve of Eratosthenes**: Marks composite multiples of primes up to `sqrt(limit)` to generate all primes `<= limit`.

---

## Time and Space Complexity Table

| Algorithm | Best Time | Average Time | Worst Time | Space Complexity | Notes |
|---|---|---|---|---|---|
| Linear Search | O(1) | O(n) | O(n) | O(1) | Works on unsorted arrays |
| Binary Search (Iterative) | O(1) | O(log n) | O(log n) | O(1) | Requires sorted array |
| Binary Search (Recursive) | O(1) | O(log n) | O(log n) | O(log n) | Call stack overhead |
| Bubble Sort | O(n) | O(n^2) | O(n^2) | O(1) | Stable; early-exit flag |
| Selection Sort | O(n^2) | O(n^2) | O(n^2) | O(1) | Unstable; <= n-1 swaps |
| Insertion Sort | O(n) | O(n^2) | O(n^2) | O(1) | Stable; adaptive |
| Merge Sort | O(n log n) | O(n log n) | O(n log n) | O(n) | Stable divide & conquer |
| Quick Sort | O(n log n) | O(n log n) | O(n^2) | O(log n) | Unstable; median-of-three |
| Factorial (Recursive) | O(n) | O(n) | O(n) | O(n) | Guarded at n <= 20 |
| Fibonacci (Naive) | O(1) | O(2^n) | O(2^n) | O(n) | Educational baseline |
| Fibonacci (Memoized) | O(1) | O(n) | O(n) | O(n) | Caches overlapping subproblems |
| Binary Power | O(1) | O(log n) | O(log n) | O(log n) | Handles negative exponents |
| Tower of Hanoi | O(1) | O(2^n) | O(2^n) | O(n) stack | Generates 2^n - 1 moves |
| Prime Check (`6k +/- 1`) | O(1) | O(sqrt(n)) | O(sqrt(n)) | O(1) | Checks up to sqrt(n) |
| Sieve of Eratosthenes | O(n log log n) | O(n log log n) | O(n log log n) | O(n) | Generates primes <= limit |
| Euclidean GCD / LCM | O(1) | O(log min(a,b)) | O(log min(a,b)) | O(1) | Iterative modulo reduction |

---

## Testing Instructions

Run the complete JUnit 5 test suite:

```bash
mvn test
```

Run a specific test class:

```bash
mvn test -Dtest=BinarySearchTreeTest
```

---

## Future Improvements

- Add AVL / Red-Black self-balancing tree comparisons alongside `BinarySearchTree`
- Add Graph algorithms (BFS, DFS, Dijkstra's shortest path) and Min/Max Heap (Priority Queue)
- Export sorting benchmark results to CSV or JSON reports
- Add Maven Wrapper (`mvnw` / `mvnw.cmd`) and a GitHub Actions CI workflow (`.github/workflows/ci.yml`)
