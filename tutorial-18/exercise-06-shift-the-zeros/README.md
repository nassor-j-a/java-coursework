# Exercise 5-6: Shift the Zeros

## Description

This program implements a static method called `shiftZeroes(Queue q)`.

The method moves all zeroes in a queue to the rear while preserving the original order of non-zero elements.

The original queue is modified directly.

## Data Structures

The solution uses only instances of the Stack and Queue classes.

- Original Queue: holds the input and final result.
- Temporary Queue: stores non-zero elements while preserving their order.
- Temporary Stack: stores zero elements.

## Algorithm

1. Record the original queue size.
2. Create a temporary queue and a temporary stack.
3. Process exactly the original number of elements.
4. Remove each element from the original queue.
5. If the element is zero, push it onto the temporary stack.
6. Otherwise, enqueue it into the temporary queue.
7. Move all non-zero elements back into the original queue.
8. Pop all zeroes from the temporary stack and enqueue them into the original queue.

## Example

Input:

```text
[5, 0, 1, 4, 3, 0, 0, 6, 1, 0]
```

Output:

```text
[5, 1, 4, 3, 6, 1, 0, 0, 0, 0]
```

The relative order of non-zero elements remains unchanged.

## Complexity Analysis

- Time complexity: O(n).
- Auxiliary space complexity: O(n).

Here, n represents the original number of queue elements.

## Compilation and Execution

From the exercise directory:

```bash
javac -d out \
../exercise-01-reverse-queue/src/main/java/tutorial18/exercise01reversequeue/Queue.java \
../exercise-01-reverse-queue/src/main/java/tutorial18/exercise01reversequeue/Stack.java \
src/main/java/tutorial18/exercise06shiftthezeros/*.java
```

Run:

```bash
java -cp out tutorial18.exercise06shiftthezeros.Main
```