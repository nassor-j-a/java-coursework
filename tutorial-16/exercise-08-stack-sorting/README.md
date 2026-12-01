# Exercise 3-8: Stack Sorting

## Problem Description

Write an external Java method to sort a stack by placing smaller elements towards the bottom.

The stack must be sorted in descending order from top to bottom.

## Example

**Input (top to bottom):**

```text
3
1
5
2
4
```

**Output (top to bottom):**

```text
5
4
3
2
1
```

## Approach: Auxiliary Stack

The solution uses an auxiliary stack to sort the original stack.

### Algorithm

1. Create an auxiliary stack.
2. Pop an element from the original stack.
3. Compare it with the top element of the auxiliary stack.
4. While the auxiliary stack's top element is smaller than the current element, move it back to the original stack.
5. Push the current element onto the auxiliary stack.
6. Repeat until the original stack is empty.
7. Transfer all elements back to the original stack.

The result is a stack sorted in descending order from top to bottom.

## Complexity Analysis

- **Time Complexity:** O(n²)
  - In the worst case, elements may need to be moved repeatedly between the stacks.

- **Space Complexity:** O(n)
  - An auxiliary stack stores the elements during sorting.

Where `n` represents the number of elements in the original stack.

## Technologies

- Java
- Stack Data Structure
- Auxiliary Stack
- Insertion Sort Concept

## Key Learning Outcomes

- Understanding stack-based sorting.
- Using auxiliary stacks.
- Implementing insertion-sort-like logic with stacks.
- Understanding time and space complexity.