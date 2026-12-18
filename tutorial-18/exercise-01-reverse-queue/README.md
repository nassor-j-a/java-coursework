# Tutorial 18 – Exercise 5-1: Reverse Queue

## Overview

This exercise implements a method that reverses the elements of a queue using only queues and stacks.

The implementation uses:

- A Queue ADT implemented using a circular array.
- A Stack ADT implemented using an array.
- A temporary stack to reverse the queue elements.

## Project Structure

```text
exercise-01-reverse-queue/
├── README.md
└── src/
    └── main/
        └── java/
            └── tutorial18/
                └── exercise01reversequeue/
                    ├── Stack.java
                    ├── Queue.java
                    ├── QueueReverser.java
                    └── Main.java
```

## Implementation

### Stack.java

Implements a stack using an array.

Methods:
- `push(Object k)`: Adds an element to the top.
- `pop()`: Removes and returns the top element.
- `size()`: Returns the number of elements.
- `top()`: Returns the top array index.
- `isEmpty()`: Checks whether the stack is empty.
- `isFull()`: Checks whether the stack is full.

### Queue.java

Implements a queue using a circular array.

Methods:
- `enqueue(Object k)`: Adds an element at the rear.
- `dequeue()`: Removes and returns the front element.
- `size()`: Returns the number of elements.
- `peek()`: Returns the front array index.
- `isEmpty()`: Checks whether the queue is empty.
- `isFull()`: Checks whether the queue is full.

### QueueReverser.java

Implements:

```java
public static void reverse(Queue queue)
```

The method:

1. Creates a temporary stack.
2. Dequeues every element from the queue and pushes it onto the stack.
3. Pops every element from the stack and enqueues it back into the queue.

The LIFO behaviour of the stack reverses the original FIFO sequence.

### Main.java

Tests the queue reversal using five String objects.

## Example

Original queue:

```text
A B C D E
```

Reversed queue:

```text
E D C B A
```

## Complexity Analysis

Let `n` represent the number of elements in the queue.

| Operation | Time Complexity |
|---|---|
| Create temporary stack | O(1) |
| Queue-to-stack transfer | O(n) |
| Stack-to-queue transfer | O(n) |
| `reverse()` | O(n) |

**Auxiliary Space Complexity:** O(n), because the temporary stack stores all queue elements.

## Compilation and Execution

From the exercise directory:

```bash
javac -d out src/main/java/tutorial18/exercise01reversequeue/*.java
```

Run:

```bash
java -cp out tutorial18.exercise01reversequeue.Main
```

## Testing

The `Main` class tests:

1. Creating a queue.
2. Inserting elements.
3. Displaying the original queue.
4. Reversing the queue.
5. Displaying the reversed queue.
6. Checking the queue size and empty status.

The reversal method preserves all original elements and changes only their order.