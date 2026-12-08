# Exercise 3-14: Special Stack

## Description

This exercise implements a `SpecialStack` that supports standard stack operations and an additional `getMin()` operation.

The `getMin()` method returns the smallest element currently stored in the stack.

All operations must run in O(1) time.

## Implementation

The implementation uses two stack objects:

1. **Values stack:** Stores all elements.
2. **Minimums stack:** Tracks the minimum elements.

When pushing an element, it is added to the minimums stack if it is smaller than or equal to the current minimum.

When popping an element, it is also removed from the minimums stack if it matches the current minimum.

The implementation reuses the `ArrayStack` class from Exercise 3-11.

## Supported Operations

- `push(int k)` – Adds an element.
- `pop()` – Removes and returns the top element.
- `top()` – Returns the top element without removing it.
- `getMin()` – Returns the minimum element.
- `isEmpty()` – Checks whether the stack is empty.
- `isFull()` – Checks whether the stack is full.
- `size()` – Returns the number of elements.

## Complexity Analysis

| Operation | Time Complexity |
|---|---|
| push() | O(1) |
| pop() | O(1) |
| top() | O(1) |
| getMin() | O(1) |
| isEmpty() | O(1) |
| isFull() | O(1) |
| size() | O(1) |

Space complexity: O(n).

## Duplicate Minimum Values

The implementation uses `<=` when deciding whether to push onto the minimums stack.

This handles duplicate minimum values correctly. Each occurrence is tracked separately, so removing one occurrence does not incorrectly remove the remaining minimum.

## Project Structure

```text
exercise-14-special-stack/
├── README.md
└── src/
    └── main/
        └── java/
            └── tutorial16/
                └── exercise14specialstack/
                    ├── SpecialStack.java
                    └── Main.java
```