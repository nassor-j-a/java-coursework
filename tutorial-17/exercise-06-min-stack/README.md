# Exercise 4-6: Min Stack Implementation

## Objective

Implement a `SpecialStack` that supports standard stack operations and an additional `getMin()` operation.

All operations must execute in O(1) time.

## Data Structure

The implementation uses two instances of Java's standard `Stack<Integer>`:

1. `stack` stores all elements.
2. `minStack` tracks the minimum elements.

No arrays, lists, or other data structures are used.

## Implemented Methods

| Method | Description | Time Complexity |
|---|---|---:|
| `push(int value)` | Adds an element to the stack | O(1) |
| `pop()` | Removes and returns the top element | O(1) |
| `peek()` | Returns the top element without removing it | O(1) |
| `getMin()` | Returns the minimum element | O(1) |
| `isEmpty()` | Checks whether the stack is empty | O(1) |
| `size()` | Returns the number of elements | O(1) |

## Approach

When pushing an element:
- Push it onto the main stack.
- If the minimum stack is empty or the new value is less than or equal to its top, push it onto the minimum stack.

When popping an element:
- Remove the top element from the main stack.
- If it equals the top of the minimum stack, remove it from the minimum stack too.

The `getMin()` method simply returns the top of the minimum stack.

Using `<=` when pushing handles duplicate minimum values correctly.

## Example

Push the following values:

```text
5, 3, 7, 2, 4
```

The minimum values after each operation are:

| Operation | Minimum |
|---|---:|
| Push 5 | 5 |
| Push 3 | 3 |
| Push 7 | 3 |
| Push 2 | 2 |
| Push 4 | 2 |
| Pop 4 | 2 |
| Pop 2 | 3 |

## Complexity Analysis

- Time Complexity: O(1) for every implemented operation.
- Space Complexity: O(n), where n is the number of elements in the main stack.

## Files

- `SpecialStack.java` – Implements the special stack.
- `Main.java` – Tests the stack operations and minimum tracking.

## Compile and Run

From the exercise directory:

```bash
javac -d out src/main/java/tutorial17/exercise06minstack/*.java
```

Run:

```bash
java -cp out tutorial17.exercise06minstack.Main
```