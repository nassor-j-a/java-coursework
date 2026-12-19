# Tutorial 18 – Exercise 5-2: Mirror Using Queues

## Overview

This exercise implements a method that returns the mirror image of a queue containing integers.

The mirror image consists of:

1. The original sequence in reverse order.
2. The original sequence in its original order.

Only queues are used. The original queue is allowed to be destroyed.

## Example

Original sequence:

```text
1, 8, 15, 7, 2
```

Mirror image:

```text
2, 7, 15, 8, 1, 1, 8, 15, 7, 2
```

## Project Structure

```text
exercise-02-mirror-using-queues/
├── README.md
└── src/
    └── main/
        └── java/
            └── tutorial18/
                └── exercise02mirrorusingqueues/
                    ├── QueueMirror.java
                    └── Main.java
```

The implementation reuses `Queue.java` from Tutorial 18 Exercise 5-1.

## Implementation

### QueueMirror.java

Implements:

```java
public static Queue mirror(Queue original)
```

The algorithm:

1. Copies the original sequence into a temporary queue while restoring the input queue.
2. Rotates the input queue to move its last remaining element to the front.
3. Removes that element and adds it to the result queue.
4. Repeats until the input queue is empty.
5. Transfers the preserved original sequence into the result queue.
6. Returns the mirrored queue.

Only queue operations are used.

### Main.java

Tests:

- A queue containing five integers.
- A queue containing one integer.
- An empty queue.

## Complexity Analysis

Let `n` represent the number of elements in the original queue.

| Operation | Time Complexity |
|---|---|
| Copy original sequence | O(n) |
| Extract elements in reverse order | O(n²) |
| Append original sequence | O(n) |
| `mirror()` overall | O(n²) |

**Auxiliary Space Complexity:** O(n), because the algorithm uses two additional queues whose capacities are proportional to the input size.

## Compilation and Execution

From the exercise directory:

```bash
javac -d out \
../exercise-01-reverse-queue/src/main/java/tutorial18/exercise01reversequeue/Queue.java \
src/main/java/tutorial18/exercise02mirrorusingqueues/*.java
```

Run:

```bash
java -cp out tutorial18.exercise02mirrorusingqueues.Main
```

## Important Notes

- The original queue is destroyed during the reversal process.
- The result contains exactly twice the original number of elements.
- The reversed sequence appears before the original sequence.
- No stacks, arrays, lists, or other data structures are used by the mirror algorithm.