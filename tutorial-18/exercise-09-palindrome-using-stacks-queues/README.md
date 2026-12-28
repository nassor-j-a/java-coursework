# Exercise 5-9: Palindrome Using Stacks and Queues

## Description

This program implements a class called `Palindrome` with the method:

```java
public static boolean isPalindrome(String phrase)
```

The method determines whether a word or sentence reads the same forwards and backwards.

It uses a Stack and a Queue to compare characters from opposite ends.

## Data Structures

The solution uses:

- Stack: stores the first half of the string.
- Queue: stores the second half of the string.

The stack reverses the order of the first half, while the queue preserves the order of the second half.

## Algorithm

1. Normalize the input by converting it to lowercase and removing spaces and punctuation.
2. Calculate the midpoint of the string.
3. Push the first half of the characters onto a stack.
4. Enqueue the second half of the characters into a queue.
5. For odd-length strings, skip the middle character.
6. Pop one character from the stack and dequeue one character from the queue.
7. Compare the two characters.
8. If any pair differs, return false.
9. If all pairs match, return true.

## Examples

| Input | Result |
|---|---|
| MADAM | true |
| RADAR | true |
| NOON | true |
| RACE CAR | true |
| NEVER ODD OR EVEN | true |
| HELLO | false |
| JAVA | false |

## Complexity Analysis

- Time complexity: O(n).
- Auxiliary space complexity: O(n).

Here, n represents the length of the input string.

## Compilation and Execution

From the exercise directory:

```bash
javac -d out \
../exercise-01-reverse-queue/src/main/java/tutorial18/exercise01reversequeue/Stack.java \
../exercise-01-reverse-queue/src/main/java/tutorial18/exercise01reversequeue/Queue.java \
src/main/java/tutorial18/exercise09palindromeusingstacksqueues/*.java
```

Run:

```bash
java -cp out tutorial18.exercise09palindromeusingstacksqueues.Main
```