# Exercise 3-7: Pancake Stack Sorting

## Problem Description

Implement an external Java method:

```java
void stackSort(ObjectStack s)
```

The method sorts a stack of integers using the Pancake Sorting algorithm.

The smallest pancake must be at the top, and the largest pancake must be at the bottom.

The algorithm works by repeatedly finding the largest pancake in the unsorted portion of the stack and moving it into its correct position using stack flips.

## Example

**Input (top to bottom):**

```text
5
2
3
4
1
```

**Output (top to bottom):**

```text
1
2
3
4
5
```

## Algorithm: Pancake Sorting

The algorithm performs the following steps:

1. Find the largest element in the unsorted portion of the stack.
2. If the largest element is not already at the top, flip the stack up to its position.
3. Flip the entire unsorted portion to move the largest element to its correct position at the bottom.
4. Reduce the unsorted portion by one element.
5. Repeat until the stack is sorted.

## Stack Operations

The implementation uses only the permitted `ObjectStack` operations:

- `push(Object o)`
- `pop()`
- `top()`
- `isEmpty()`
- `isFull()`
- `size()`

Auxiliary stacks are used temporarily to find elements and perform flips.

No arrays, lists, or other collections are used.

## Complexity Analysis

- **Time Complexity:** O(n²)
  - Finding the largest element requires traversing the unsorted portion.
  - Each sorting iteration performs a linear number of stack operations.
  - The process repeats for each element.

- **Space Complexity:** O(n)
  - Auxiliary stacks temporarily store elements during the sorting process.

Where `n` represents the number of pancakes.

## Technologies

- Java
- Stack Data Structure
- Pancake Sorting
- Auxiliary Stacks

## Key Learning Outcomes

- Understanding the Pancake Sorting algorithm.
- Implementing stack-based sorting.
- Performing prefix reversals using stacks.
- Working with auxiliary stacks.
- Understanding sorting algorithm complexity.