# Exercise 4-3: Infix to Postfix

## Objective

Implement a static method `infixToPostfix(String infix)` that converts an infix expression into postfix notation using a stack.

The input contains only:
- Digits from `0` to `9`
- Addition operator (`+`)
- Multiplication operator (`*`)

## Approach

The algorithm uses a stack to temporarily store operators and a `StringBuilder` to construct the postfix expression.

1. Read the infix expression from left to right.
2. If the current character is a digit, append it directly to the postfix expression.
3. If it is an operator:
   - Compare its precedence with the operator at the top of the stack.
   - Pop operators with equal or higher precedence.
   - Push the current operator onto the stack.
4. After processing all characters, pop and append the remaining operators.

### Operator precedence

| Operator | Precedence |
|---|---:|
| `*` | 2 |
| `+` | 1 |

Using `>=` when comparing precedence also handles left associativity.

## Example

**Input:**
```text
1+2*3+4
```

**Output:**
```text
123*+4+
```

## Complexity Analysis

Let `n` represent the number of characters in the expression.

- Time Complexity: O(n)
- Auxiliary Space Complexity: O(n)

Each operator is pushed onto and popped from the stack at most once.

## Files

- `InfixToPostfix.java` – Contains the infix-to-postfix conversion method.
- `Main.java` – Tests the conversion with sample expressions.

## Compile and Run

Compile from the exercise directory:

```bash
javac -d out \
../exercise-02-check-for-subsequence/src/main/java/tutorial17/exercise02checkforsubsequence/StackObj.java \
src/main/java/tutorial17/exercise03infixtopostfix/*.java
```

Run:

```bash
java -cp out tutorial17.exercise03infixtopostfix.Main
```