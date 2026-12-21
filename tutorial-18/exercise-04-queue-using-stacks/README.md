# Exercise 5-4: Queue Using Stacks

## Description

This program implements the Queue ADT using only stacks.

A queue follows FIFO (First In, First Out), while a stack follows LIFO (Last In, First Out).

The implementation uses two stacks to reproduce queue behaviour.

## Implementation

The program uses the `Stack` class from Exercise 5-1.

It maintains two stacks:

- `inputStack`: receives newly added elements.
- `outputStack`: supplies elements for removal.

### Enqueue

New elements are pushed onto `inputStack`.

### Dequeue

If `outputStack` is empty, all elements from `inputStack` are transferred to `outputStack`.

The top element of `outputStack` is then removed and returned.

### Peek

Returns the front element without removing it. The implementation temporarily pops the element and pushes it back.

### Other methods

- `size()`: returns the combined size of both stacks.
- `isEmpty()`: checks whether both stacks are empty.
- `isFull()`: checks whether the queue has reached its capacity.

## Example

Enqueue:

```text
A, B, C
```

Input stack:

```text
Top → C
      B
      A
```

After transferring to the output stack:

```text
Top → A
      B
      C
```

Dequeue removes A first, preserving FIFO behaviour.

## Complexity Analysis

| Operation | Time Complexity |
|---|---|
| Enqueue | O(1) |
| Dequeue | O(1) amortized |
| Peek | O(1) amortized |
| Size | O(1) |
| Is Empty | O(1) |
| Is Full | O(1) |

Worst-case time for dequeue and peek is O(n), when elements need to be transferred.

Space complexity: O(n).

## Compilation and Execution

From the exercise directory:

```bash
javac -d out \
../exercise-01-reverse-queue/src/main/java/tutorial18/exercise01reversequeue/Stack.java \
src/main/java/tutorial18/exercise04queueusingstacks/*.java
```

Run:

```bash
java -cp out tutorial18.exercise04queueusingstacks.Main
```