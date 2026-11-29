# Exercise 3-6: Next Smaller Element

## Problem Description

Given an array of integers, find the next smaller element for each element in the array.

The next smaller element of an element `A[i]` is the first element to its right that is strictly smaller than `A[i]`.

If no smaller element exists, return `-1`.

## Examples

### Example 1

**Input:**
```text
[4, 5, 2, 10, 8]
```

**Output:**
```text
[2, 2, -1, 8, -1]
```

### Example 2

**Input:**
```text
[3, 7, 1, 9, 6]
```

**Output:**
```text
[1, 1, -1, 6, -1]
```

## Approach: Monotonic Stack

The solution uses a stack to efficiently find the next smaller element.

The algorithm traverses the array from right to left.

For each element:

1. Remove elements from the stack while they are greater than or equal to the current element.
2. If the stack is empty, the next smaller element is `-1`.
3. Otherwise, the top element of the stack is the next smaller element.
4. Push the current element onto the stack.

## Complexity Analysis

- **Time Complexity:** O(n)
  - Each element is pushed onto and popped from the stack at most once.

- **Space Complexity:** O(n)
  - The stack and result array require additional linear space.

Where `n` represents the number of elements in the input array.

## Technologies

- Java
- Stack
- Monotonic Stack
- Arrays

## Key Learning Outcomes

- Understanding monotonic stacks.
- Traversing arrays from right to left.
- Solving next-element problems efficiently.
- Applying stack operations to optimize time complexity.