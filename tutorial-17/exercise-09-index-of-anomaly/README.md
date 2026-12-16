# Exercise 4-9: Index of Anomaly

## Overview

This exercise implements a Java program that detects anomalies in bracket expressions using a stack of pairs.

Each pair stores:
- An opening bracket.
- The index of that bracket in the original expression.

The program supports:
- Round brackets: `(` and `)`
- Square brackets: `[` and `]`
- Curly brackets: `{` and `}`

The `findAnomaly(String s)` method returns:
- The zero-based index of the first detected anomaly.
- `-1` if the expression contains no anomalies.

## Project Structure

```text
exercise-09-index-of-anomaly/
├── README.md
└── src/
    └── main/
        └── java/
            └── tutorial17/
                └── exercise09indexofanomaly/
                    ├── BracketPair.java
                    ├── AnomalyDetector.java
                    └── Main.java
```

## Implementation

### BracketPair

Stores an opening bracket and its original index.

### AnomalyDetector

Implements `findAnomaly(String s)` using the `StackObj` class from Exercise 4-2.

The algorithm:

1. Reads the expression from left to right.
2. Pushes opening brackets and their indices onto the stack.
3. For each closing bracket, checks whether the stack is empty.
4. Compares the closing bracket with the opening bracket at the top of the stack.
5. Returns the current index if the brackets do not match.
6. After processing the expression, identifies the earliest unmatched opening bracket.
7. Returns `-1` if no anomaly exists.

### Main

Tests valid expressions, unmatched opening brackets, unmatched closing brackets, and mismatched bracket types.

## Complexity Analysis

Let `n` represent the expression length.

| Operation | Time Complexity |
|---|---|
| Stack creation | O(1) |
| Processing expression | O(n) |
| Bracket matching | O(1) per comparison |
| Finding unmatched opening brackets | O(n) |
| `findAnomaly()` | O(n) |

**Space Complexity:** O(n), because the stack may store up to `n` bracket pairs.

## Compilation and Execution

The implementation reuses `StackObj` from Exercise 4-2.

From the exercise directory, compile:

```bash
javac -d out \
../exercise-02-check-for-subsequence/src/main/java/tutorial17/exercise02checkforsubsequence/StackObj.java \
src/main/java/tutorial17/exercise09indexofanomaly/*.java
```

Run:

```bash
java -cp out tutorial17.exercise09indexofanomaly.Main
```

## Test Cases

| Expression | Expected Result | Explanation |
|---|---:|---|
| `{[()]}` | -1 | All brackets match. |
| `{[()}` | 1 | `[` remains unmatched. |
| `{[()]` | 0 | `{` remains unmatched. |
| `([)]` | 2 | Mismatched closing bracket. |
| `][]` | 0 | Closing bracket has no opening bracket. |
| `()` | -1 | Valid expression. |
| `{{[]}}` | -1 | Valid nested expression. |
| `((())` | 0 | Earliest opening bracket remains unmatched. |

**Note:** Indices are zero-based.