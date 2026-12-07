# Exercise 3-13: Postfix Evaluation

## Description

This exercise implements a Java class called `PostfixEv` that evaluates postfix expressions using a stack.

A postfix expression places operators after their operands. For example:

```text
2 3 4 + *
```

This represents:

```text
2 * (3 + 4) = 14
```

## Project Structure

```text
exercise-13-postfix-evaluation/
├── README.md
└── src/
    └── main/
        └── java/
            └── tutorial16/
                └── exercise13postfixevaluation/
                    ├── PostfixEv.java
                    └── Main.java
```

## Implementation

The `PostfixEv` class contains a static method:

```java
public static int evaluate(String s)
```

The method:

1. Splits the expression into tokens.
2. Reads the tokens from left to right.
3. Pushes operands onto the stack.
4. When it encounters an operator, pops the right and left operands.
5. Performs the operation and pushes the result.
6. Returns the final result from the stack.

The implementation reuses the `ArrayStack` class from Exercise 3-11.

Supported operators:

- Addition (`+`)
- Subtraction (`-`)
- Multiplication (`*`)
- Integer division (`/`)

Operands are single digits from `0` to `9`, as specified in the exercise.

## Example

Input:

```text
2 3 4 + *
```

Evaluation:

```text
3 + 4 = 7
2 * 7 = 14
```

Output:

```text
14
```

## Complexity Analysis

Let `n` be the number of tokens.

- **Time complexity:** O(n), because each token is processed once.
- **Space complexity:** O(n), because the token array and stack may each hold up to O(n) elements.

## Assumptions

- The postfix expression has valid syntax.
- Tokens are separated by whitespace.
- Operands are single-digit integers.
- Division uses Java integer division.
- Division by zero is not included in valid test expressions.