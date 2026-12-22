# Exercise 5-5: Queue of Two Queues

## Description

This program implements a `DoubleQueues` class that stores two independent queues within one class.

Each queue can store different objects and maintains its own FIFO (First In, First Out) order.

The implementation reuses the `Queue` class from Exercise 5-1.

## Implementation

The `DoubleQueues` class maintains two queue objects:

- `queue1`: stores objects belonging to the first queue.
- `queue2`: stores objects belonging to the second queue.

Each queue has an independent capacity.

### Constructors

- `DoubleQueues(int capacity)` creates two queues with the same capacity.
- `DoubleQueues(int capacity1, int capacity2)` creates queues with different capacities.

### Queue operations

| Method | Description |
|---|---|
| `enqueue1(Object x)` | Adds an object to the first queue. |
| `enqueue2(Object x)` | Adds an object to the second queue. |
| `dequeue1()` | Removes and returns the front object from the first queue. |
| `dequeue2()` | Removes and returns the front object from the second queue. |
| `size1()` | Returns the first queue's size. |
| `size2()` | Returns the second queue's size. |
| `isEmpty1()` | Checks whether the first queue is empty. |
| `isEmpty2()` | Checks whether the second queue is empty. |
| `isFull1()` | Checks whether the first queue is full. |
| `isFull2()` | Checks whether the second queue is full. |
| `totalSize()` | Returns the combined number of objects. |
| `areBothEmpty()` | Checks whether both queues are empty. |
| `areBothFull()` | Checks whether both queues are full. |

## Example

```java
DoubleQueues queues = new DoubleQueues(3, 2);

queues.enqueue1("Apple");
queues.enqueue1("Banana");

queues.enqueue2(100);
queues.enqueue2(200);

System.out.println(queues.dequeue1());
System.out.println(queues.dequeue2());
```

Output:

```text
Apple
100
```

Removing an element from one queue does not affect the other queue.

## Corner Cases

The implementation handles:

- Attempting to enqueue into a full queue.
- Attempting to dequeue from an empty queue.
- Supplying null objects.
- Invalid queue capacities.
- Different capacities for the two queues.
- Independent empty and full states.

## Complexity Analysis

Queue insertion, removal, size and status-checking operations take O(1) time.

Space complexity is O(n + m), where n and m represent the capacities of the two queues.

## Compilation and Execution

From the exercise directory:

```bash
javac -d out \
../exercise-01-reverse-queue/src/main/java/tutorial18/exercise01reversequeue/Queue.java \
src/main/java/tutorial18/exercise05queueoftwoqueues/*.java
```

Run:

```bash
java -cp out tutorial18.exercise05queueoftwoqueues.Main
```