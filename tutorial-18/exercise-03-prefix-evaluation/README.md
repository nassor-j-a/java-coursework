# Exercise 5-3: Prefix Evaluation

## Description

This program evaluates mathematical prefix expressions using a queue of String objects.

A prefix expression places operators before their operands.

For example:

```text
+ 10 * 2 3
```

The expression is equivalent to:

```text
10 + (2 * 3) = 16
```

## Implementation

The program uses Java's `Queue<String>` interface and `ArrayDeque` implementation.

The evaluation algorithm:

1. Inserts all expression tokens into the queue.
2. Inspects the front element.
3. If the front is an operator followed by two numeric operands, evaluates the operation.
4. Removes the operator and its operands.
5. Inserts the calculated result at the rear.
6. If the front cannot be evaluated, moves it to the rear.
7. Repeats until one element remains.

The final element is the expression's result.

The program supports:

- Addition (`+`)
- Subtraction (`-`)
- Multiplication (`*`)
- Integer division (`/`)

It also detects invalid expressions and division by zero.

## Example

Input:

```text
+ 10 * 2 3
```

Queue transformations:

```text
+ 10 * 2 3
10 * 2 3 +
* 2 3 + 10
+ 10 6
16
```

Output:

```text
16
```

## Complexity Analysis

- Time complexity: O(n²) in the worst case.
- Space complexity: O(n).

Here, n represents the number of tokens in the expression.

## Compilation and Execution

From the exercise directory:

```bash
javac -d out src/main/java/tutorial18/exercise03prefixevaluation/*.java
```

Run:

```bash
java -cp out tutorial18.exercise03prefixevaluation.Main
```