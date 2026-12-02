# Exercise 3-9: Find Index of Closing Bracket

## Problem Description

Given a string containing brackets and the index of an opening bracket, find the index of its corresponding closing bracket.

The solution must correctly handle nested brackets.

If the opening bracket has no corresponding closing bracket, return `-1`.

## Example

**Input:**

```text
String = [ABC[23]][89]
Index  = 0
```

**Output:**

```text
8
```

The opening bracket at index 0 corresponds to the closing bracket at index 8.

## Approach: Stack

The solution uses a stack to track nested opening brackets.

### Algorithm

1. Validate the given starting index.
2. Verify that the character at that index is an opening bracket `[`.
3. Create an auxiliary stack.
4. Traverse the string starting from the given index.
5. Push every opening bracket onto the stack.
6. Pop the stack whenever a closing bracket is encountered.
7. When the stack becomes empty, return the current index.
8. Return `-1` if no matching closing bracket exists.

## Complexity Analysis

- **Time Complexity:** O(n)
  - Each character is visited at most once.

- **Space Complexity:** O(n)
  - The auxiliary stack can hold up to n opening brackets.

Where n represents the length of the expression.

## Technologies

- Java
- Stack Data Structure
- String Manipulation
- Bracket Matching

## Key Learning Outcomes

- Understanding stack-based bracket matching.
- Handling nested brackets.
- Using stacks to track opening and closing delimiters.
- Applying stack operations to string-processing problems.
- Understanding time and space complexity.