### Exercise 4-1: Average GPA

## Description

This exercise implements a method that calculates the average GPA of students stored in a stack (`StackObj`).

The method is:

```java
public static double calculateAverage(StackObj s)
```

## Implementation

The solution uses a temporary stack to preserve the original stack.

The algorithm:

1. Creates an auxiliary stack.
2. Pops each student from the original stack.
3. Retrieves the student's GPA.
4. Adds the GPA to a running total.
5. Increments the student count.
6. Pushes the student onto the temporary stack.
7. Restores the original stack.
8. Returns the total GPA divided by the number of students.

An empty stack returns `0.0`.

## Example

| Student | GPA |
| ------- | --: |
| Alice   | 3.6 |
| Brian   | 3.2 |
| Carol   | 3.8 |
| David   | 3.4 |

Average GPA:

```text
(3.6 + 3.2 + 3.8 + 3.4) / 4 = 3.50
```

## Complexity Analysis

- **Time complexity:** O(n), because each student is processed and restored once.
- **Auxiliary space complexity:** O(n), because the temporary stack stores the students during processing.

## Stack Preservation

The original stack is restored after the calculation. Its contents and order remain unchanged.

## Project Structure

```text
exercise-01-average-gpa/
├── README.md
└── src/
    └── main/
        └── java/
            └── tutorial17/
                └── exercise01averagegpa/
                    ├── Student.java
                    ├── StackObj.java
                    ├── AverageGPA.java
                    └── Main.java
```
