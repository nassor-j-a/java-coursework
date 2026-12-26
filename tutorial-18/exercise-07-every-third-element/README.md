# Exercise 5-7: Every Third Element

## Description

This program implements a method called `everyThird(Queue q)`.

It returns a new queue containing every third element of the original queue, starting from the last element and moving backwards.

The selected elements appear in reverse order.

The original queue is preserved.

## Data Structures

The solution uses only instances of the Stack and Queue classes.

- Original Queue: stores the input elements.
- Reverse Stack: reverses the original queue's order.
- Restore Stack: restores the original queue after processing.
- Result Queue: stores the selected elements.

## Algorithm

1. Record the original queue size.
2. Transfer all elements from the original queue into a stack.
3. Pop elements from the stack, starting with the original rear element.
4. Select positions 1, 4, 7, 10, and so on.
5. Enqueue selected elements into the result queue.
6. Push every processed element into a second stack.
7. Transfer elements from the second stack back into the original queue.
8. Return the result queue.

## Examples

Input:

```text
[1, 2, 3, 4, 5]
```

Output:

```text
[5, 2]
```

Input:

```text
[1, 2, 3, 4, 5, 6, 7, 8, 9, 10]
```

Output:

```text
[10, 7, 4, 1]
```

## Complexity Analysis

- Time complexity: O(n).
- Auxiliary space complexity: O(n).

Here, n represents the number of elements in the original queue.

## Compilation and Execution

From the exercise directory:

```bash
javac -d out \
../exercise-01-reverse-queue/src/main/java/tutorial18/exercise01reversequeue/Queue.java \
../exercise-01-reverse-queue/src/main/java/tutorial18/exercise01reversequeue/Stack.java \
src/main/java/tutorial18/exercise07everythirdelement/*.java
```

Run:

```bash
java -cp out tutorial18.exercise07everythirdelement.Main
```