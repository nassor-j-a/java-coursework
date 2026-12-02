# Exercise 3-10: Cube Game

## Problem Description

Implement the following Java method:

```java
static boolean check(ArrayStack x)
```

The method determines whether the sum of the top half of a stack equals the sum of the bottom half.

If the stack contains an odd number of elements, the middle element must be ignored.

The original stack must be restored to exactly the same order after the operation.

Only stacks are permitted as auxiliary data structures.

## Examples

### Example 1: Equal Halves

**Input (top to bottom):**

```text
8
4
9
3
```

**Calculation:**

```text
Top half:    8 + 4 = 12
Bottom half: 9 + 3 = 12
```

**Output:**

```text
true
```

### Example 2: Unequal Halves

**Input (top to bottom):**

```text
4
3
6
2
```

**Calculation:**

```text
Top half:    4 + 3 = 7
Bottom half: 6 + 2 = 8
```

**Output:**

```text
false
```

### Example 3: Odd Number of Elements

**Input (top to bottom):**

```text
8
4
5
9
3
```

**Calculation:**

```text
Top half:    8 + 4 = 12
Middle:      5 (ignored)
Bottom half: 9 + 3 = 12
```

**Output:**

```text
true
```

## Approach: Auxiliary Stack

The solution uses one auxiliary stack to temporarily store the elements.

### Algorithm

1. Get the original stack size.
2. Calculate half of the stack size using integer division.
3. Pop the top half of the elements and calculate their sum.
4. If the number of elements is odd, pop and ignore the middle element.
5. Pop the bottom half and calculate their sum.
6. Transfer all elements from the auxiliary stack back to the original stack.
7. Compare both sums and return the result.

## Complexity Analysis

- **Time Complexity:** O(n)
  - Every element is popped and pushed a constant number of times.

- **Space Complexity:** O(n)
  - One auxiliary stack temporarily stores all elements.

Where n represents the number of elements in the original stack.

## Technologies

- Java
- ArrayStack
- Stack Data Structure
- Auxiliary Stack

## Key Learning Outcomes

- Understanding stack-based algorithms.
- Calculating sums using stack operations.
- Handling even and odd stack sizes.
- Ignoring the middle element when necessary.
- Restoring the original stack order.
- Working with auxiliary stacks without using arrays or lists.