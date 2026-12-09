# Exercise 3-15: Midterm Exam 2015 – Stack Insertion Sort

## Description

This exercise implements insertion sort using stacks.

The objective is to rearrange an unordered stack of integers into ascending order, with the smallest element at the top and the largest at the bottom.

The implementation uses only stack operations.

## Implementation

The solution consists of three classes:

- `ObjectStack`: Implements the stack ADT.
- `StackSorting`: Contains the external static method `stackSort(ObjectStack s)`.
- `Main`: Tests the sorting algorithm.

Two auxiliary stacks are used:

1. `sorted`: Holds the elements in ascending order from top to bottom.
2. `temp`: Temporarily stores elements while inserting a new value.

The sorting algorithm:

1. Pops an element from the original stack.
2. Moves smaller elements from `sorted` to `temp`.
3. Pushes the current element onto `sorted`.
4. Restores the elements from `temp`.
5. Repeats until the original stack is empty.
6. Transfers the sorted elements back to the original stack in the required order.

## Example

Original stack, top to bottom:

```text
4, 2, 7, 3, 5
```

Sorted stack, top to bottom:

```text
2, 3, 4, 5, 7
```

## Complexity Analysis

| Case | Time Complexity |
|---|---|
| Best case | O(n) |
| Worst case | O(n²) |

Auxiliary space complexity: O(n).

## Loop Invariant

At the beginning of each outer loop iteration, the `sorted` stack contains all previously processed elements in ascending order from top to bottom.

When the original stack becomes empty, all elements have been processed and the sorted stack contains the complete sorted sequence.

## Project Structure

```text
exercise-15-stack-insertion-sort/
├── README.md
└── src/
    └── main/
        └── java/
            └── tutorial16/
                └── exercise15stackinsertionsort/
                    ├── ObjectStack.java
                    ├── StackSorting.java
                    └── Main.java
```