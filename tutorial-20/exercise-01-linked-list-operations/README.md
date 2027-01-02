# Exercise 7-1 – Linked List Operations

## Description

This exercise implements additional operations for a singly linked list using the provided `Link` and `LinkList` classes.

The exercise focuses on inserting an element at the end of a linked list using iterative and recursive approaches, and removing the last element.

## Project Structure

```text
exercise-01-linked-list-operations/
├── README.md
└── src/main/java/tutorial20/exercise01linkedlistoperations/
    ├── Link.java
    ├── LinkList.java
    └── Main.java
```

## Link Class

Each node contains:

- `data`: the object stored in the node.
- `next`: reference to the next node.

## LinkList Class

The linked list maintains a private `head` reference.

### Implemented Methods

| Method | Description |
|---|---|
| `insertFirst(Object o)` | Inserts an element at the beginning. |
| `removeFirst()` | Removes and returns the first element. |
| `getFirst()` | Returns the first element. |
| `insertLast(Object o)` | Iteratively inserts an element at the end. |
| `insertLastRecursive(Object o)` | Recursively inserts an element at the end. |
| `removeLast()` | Removes and returns the last element. |
| `getLast()` | Returns the last element. |
| `isEmpty()` | Checks whether the list is empty. |
| `toString()` | Displays the linked list. |

### Recursive Insertion

The recursive implementation uses a private helper method.

The base case occurs when the current node's `next` reference is `null`. The new node is then attached to the current node.

Otherwise, the method calls itself with the next node.

### Removal of the Last Element

The iterative `removeLast()` implementation handles three cases:

1. Empty list: throws an `IllegalStateException`.
2. One node: removes the head.
3. Multiple nodes: traverses to the second-last node and disconnects the last node.

## Complexity Analysis

| Method | Time Complexity | Auxiliary Space |
|---|---|---|
| `insertFirst()` | O(1) | O(1) |
| `removeFirst()` | O(1) | O(1) |
| `insertLast()` | O(n) | O(1) |
| `insertLastRecursive()` | O(n) | O(n) |
| `removeLast()` | O(n) | O(1) |
| `getFirst()` | O(1) | O(1) |
| `getLast()` | O(n) | O(1) |
| `isEmpty()` | O(1) | O(1) |

## Testing

The test driver demonstrates:

- Inserting at the beginning.
- Iterative insertion at the end.
- Recursive insertion at the end.
- Retrieving the first and last elements.
- Removing the last element.
- Removing the first element.
- Removing the only remaining element.
- Handling removal from an empty list.

## Compile and Run

From the exercise directory:

```bash
javac -d out src/main/java/tutorial20/exercise01linkedlistoperations/*.java
java -cp out tutorial20.exercise01linkedlistoperations.Main
```