# Exercise 5-8: Anagrams

## Description

This program implements a static method:

```java
static boolean anagrams(String a, String b)
```

The method determines whether two strings are anagrams.

An anagram is a word formed by rearranging all the characters of another word, using every character exactly once.

Examples:

- `post` and `stop` are anagrams.
- `listen` and `silent` are anagrams.
- `hello` and `world` are not anagrams.

## Data Structures

The solution uses two instances of the Queue class.

- Queue A stores the characters of the first string.
- Queue B stores the characters of the second string.

No arrays, lists, maps, or sorting algorithms are used in the evaluation method.

## Algorithm

1. Check that neither input is null.
2. Check that both strings have the same length.
3. Create two queues.
4. Enqueue every character of the first string into Queue A.
5. Enqueue every character of the second string into Queue B.
6. Dequeue one character from Queue A.
7. Rotate Queue B until a matching character is found or every remaining character has been checked.
8. If a match is found, remove that character from Queue B.
9. Repeat until Queue A is empty.
10. Return true if Queue B is also empty; otherwise, return false.

## Example

Input:

```text
a = "post"
b = "stop"
```

Initial queues:

```text
Queue A: p o s t
Queue B: s t o p
```

The algorithm rotates Queue B until it finds a matching character.

After matching all characters, both queues become empty.

Output:

```text
true
```

## Assumptions

- Comparison is case-sensitive.
- Spaces are treated as ordinary characters.
- Repeated characters must occur the same number of times.
- Null inputs return false.
- Two empty strings return true.

## Complexity Analysis

- Time complexity: O(n²).
- Space complexity: O(n).

Here, n represents the length of either input string.

## Compilation and Execution

From the exercise directory:

```bash
javac -d out \
../exercise-01-reverse-queue/src/main/java/tutorial18/exercise01reversequeue/Queue.java \
src/main/java/tutorial18/exercise08anagrams/*.java
```

Run:

```bash
java -cp out tutorial18.exercise08anagrams.Main
```