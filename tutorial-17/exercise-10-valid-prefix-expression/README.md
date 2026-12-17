# Exercise 4-10: Valid Prefix Expression

## Overview

This exercise implements an algorithm to determine whether an arithmetic expression follows prefix notation.

In prefix notation, operators appear before their operands.

Examples:

- `* 1 2` – Valid
- `* + 1 2 3` – Valid
- `1 2 *` – Invalid
- `+ 1` – Invalid

## Algorithm

The solution uses a counter called `slots`.

Initially, `slots = 1`, representing the one complete expression required.

For each token, processed from left to right:

- If the token is an operand, decrement `slots`.
- If the token is a binary operator, increment `slots`.
- If `slots` reaches zero before all tokens are processed, the expression is invalid.

After processing all tokens, the expression is valid only if `slots` equals zero.

## Pseudocode

```text
Algorithm isValidPrefix(expression):

    tokens = split expression into tokens
    slots = 1

    FOR each token from left to right:

        IF slots == 0:
            RETURN false

        IF token is an operand:
            slots = slots - 1

        ELSE IF token is a binary operator:
            slots = slots + 1

        ELSE:
            RETURN false

    RETURN slots == 0
```

## Java Implementation

The project contains:

- `PrefixValidator.java`: Implements the prefix validation algorithm.
- `Main.java`: Tests valid and invalid prefix expressions.

Supported operators:

- Addition (`+`)
- Subtraction (`-`)
- Multiplication (`*`)
- Division (`/`)

Operands can be integers, decimal numbers or variable names.

Tokens must be separated by whitespace.

## Complexity Analysis

Let `n` represent the number of tokens.

| Operation | Time Complexity |
|---|---|
| Token processing | O(n) |
| Operator checking | O(1) per token |
| Updating slots | O(1) per token |
| Overall algorithm | O(n) |

The pseudocode requires O(1) auxiliary space when tokens are processed directly from a stream.

The Java implementation uses O(n) additional space for the token array.

## Compilation and Execution

From the exercise directory:

```bash
javac -d out src/main/java/tutorial17/exercise10validprefixexpression/*.java
```

Run:

```bash
java -cp out tutorial17.exercise10validprefixexpression.Main
```

## Test Cases

| Expression | Expected Result |
|---|---|
| `* 1 2` | Valid |
| `+ 5 3` | Valid |
| `* + 1 2 3` | Valid |
| `1 2 *` | Invalid |
| `+ 1` | Invalid |
| `+ 1 2 3` | Invalid |
| `* + 1 2` | Invalid |
| `/ * 8 4 2` | Valid |
| `+ x y` | Valid |
| Empty expression | Invalid |