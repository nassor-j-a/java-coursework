# Exercise 5-10 – Deque

## Description

This exercise implements a Deque (double-ended queue) using a circular array.

A deque allows insertion, removal and inspection at both ends.

## Project Structure

```text
exercise-10-deque/
├── README.md
└── src/main/java/tutorial18/exercise10deque/
    ├── Deque.java
    └── Main.java
```

## Implementation

The `Deque` class uses:

- `Object[] elements` to store objects.
- `front` to track the first element.
- `size` to track the number of stored elements.

Circular indexing allows the array to reuse positions after reaching either end.

### Implemented Methods

| Method | Description |
|---|---|
| `insertFirst(Object o)` | Inserts an element at the front. |
| `insertLast(Object o)` | Inserts an element at the rear. |
| `removeFirst()` | Removes and returns the front element. |
| `removeLast()` | Removes and returns the rear element. |
| `peekFront()` | Returns the front element without removing it. |
| `peekRear()` | Returns the rear element without removing it. |
| `isEmpty()` | Checks whether the deque is empty. |
| `isFull()` | Checks whether the deque is full. |
| `size()` | Returns the number of elements. |

## Error Handling

- Inserting into a full deque throws `IllegalStateException`.
- Removing or inspecting an empty deque throws `NoSuchElementException`.
- A non-positive capacity throws `IllegalArgumentException`.

## Testing

`Main.java` tests:

- Insertion at both ends.
- Removal from both ends.
- Inspection of front and rear elements.
- Circular array wraparound.
- Size, empty and full checks.
- Removing all elements.

## Complexity Analysis

| Operation | Time Complexity |
|---|---|
| `insertFirst()` | O(1) |
| `insertLast()` | O(1) |
| `removeFirst()` | O(1) |
| `removeLast()` | O(1) |
| `peekFront()` | O(1) |
| `peekRear()` | O(1) |
| `isEmpty()` | O(1) |
| `isFull()` | O(1) |
| `size()` | O(1) |

**Space Complexity:** O(n), where n is the array capacity.

## Compile and Run

From the exercise directory:

```bash
javac -d out src/main/java/tutorial18/exercise10deque/*.java
java -cp out tutorial18.exercise10deque.Main
```