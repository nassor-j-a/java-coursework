# Exercise 4-5: Duplicating Elements of a Stack

## Objective

Implement a static method:

```java
StackObj createDuplicates(StackObj strings, StackObj integers)
```

The method receives two stacks of equal size:
- A stack containing strings.
- A stack containing integers representing repetition counts.

It returns a new stack in which each string is repeated according to its corresponding integer.

## Approach

The implementation uses two temporary stacks to preserve the original input stacks.

1. Transfer the original stacks into temporary stacks.
2. Calculate the total number of elements required in the result.
3. Process the temporary stacks from bottom to top.
4. Push each string into the result stack according to its repetition count.
5. Restore the original input stacks.

## Example

Original string stack (top to bottom):

```text
Hend
Abdellatif
Slim
```

Original integer stack (top to bottom):

```text
1
3
2
```

Result stack (top to bottom):

```text
Hend
Abdellatif
Abdellatif
Abdellatif
Slim
Slim
```

## Complexity Analysis

Let `n` be the number of input elements and `k` be the total number of repetitions.

- Time Complexity: O(n + k)
- Auxiliary Space Complexity: O(n + k), including the result stack.

## Files

- `StackDuplicator.java` – Implements the duplication algorithm.
- `Main.java` – Tests the method and verifies that the original stacks remain unchanged.

## Compile and Run

From the exercise directory:

```bash
javac -d out \
../exercise-02-check-for-subsequence/src/main/java/tutorial17/exercise02checkforsubsequence/StackObj.java \
src/main/java/tutorial17/exercise05duplicatingstackelements/*.java
```

Run:

```bash
java -cp out tutorial17.exercise05duplicatingstackelements.Main
```