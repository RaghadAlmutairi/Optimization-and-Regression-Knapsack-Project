# Exact and Approximate methods to solve Knapsack problem
**Course:** CCAI-311 — Optimization and Regression (2023)  
**Project:** Exact and Approximate methods to solve Knapsack problem  
**Authors:** Ryouf Alghamdi, Raghad Almutairi, Raneem Alkhathami

---

## Project summary
This project implements three approaches to solve the 0/1 Knapsack Problem:

1. **CPLEX model (`cplex_1`)** — Uses IBM ILOG CPLEX Java API to build and solve the knapsack as an integer linear program (requires CPLEX installation).
2. **Dynamic Programming (Exact) (`Exact1`)** — Classic exact DP table approach that finds optimal value and selected items.
3. **Greedy Approximation (`Greedy`)** — A greedy heuristic that sorts items by value/weight ratio and selects items while capacity allows.

---

## Repository structure
```
Optimization_and_Regression_project/
├─ README.md
├─ input.txt              # sample instance for Exact1 (small)
├─ instances_sample.txt   # sample instance for Greedy / CPLEX
├─ src/
│  ├─ com/
│  │  ├─ mycompany/
│  │  │  ├─ greedy/
│  │  │  │  └─ Greedy.java
│  │  │  ├─ exact1/
│  │  │  │  └─ Exact1.java
│  │  │  └─ cplex/
│  │  │     └─ cplex_1.java
└─ run_examples.txt
```

---

## Prerequisites
- Java JDK 11+ installed.
- To run `cplex_1.java` you must have **IBM ILOG CPLEX Optimization Studio** installed and its Java libraries (`cplex.jar`, `concert.jar`) available on the classpath.
- `Exact1` and `Greedy` use only standard Java libraries.

---

## Compile & Run (command-line)
From the repository root:

### Compile all
```bash
javac -d out src/com/mycompany/greedy/Greedy.java src/com/mycompany/exact1/Exact1.java src/com/mycompany/cplex/cplex_1.java
```

### Run Exact (dynamic programming)
```bash
# ensure input.txt is in the working directory
java -cp out com.mycompany.exact1.Exact1
```

### Run Greedy (approximate)
```bash
java -cp out com.mycompany.greedy.Greedy
```

### Run CPLEX (if installed)
```bash
# include CPLEX jars; adjust path to your cplex installation
java -cp "out:/path/to/CPLEX/cplex.jar:/path/to/CPLEX/concert.jar" com.mycompany.cplex.cplex_1
```

---

## Input format (used in sample files)
First line: `<n> <W>`  
Following `n` lines: `<value> <weight>` (space separated)

Example:
```
5 10
10 6
6 4
12 9
7 5
5 2
```

---

## Notes & Remarks
- The `cplex_1` file provided is the project’s original CPLEX Java code. It expects CPLEX libraries and will export a `.lp` file and print the optimal solution if CPLEX is available.
- `Exact1` prints the DP table (for illustration), the optimal value, and which items were selected.
- `Greedy` prints the selected items by the value/weight ratio and the approximate maximum value.
- The provided sample input files are small and intended to test/verify functionality quickly.
- If you want me to adapt the code to read different file paths, add unit tests, or convert to a Maven/Gradle project, tell me and I'll update the files.

---

## Authors / Attribution
Project original authors: Ryouf Alghamdi, Raghad Almutairi, Raneem Alkhathami. This package reconstructs and organizes the code from the submitted PDF into a ready-to-download project.