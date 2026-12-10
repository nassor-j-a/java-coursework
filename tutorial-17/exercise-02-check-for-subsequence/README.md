# Exercise 4-2: Check for Subsequence

## Description

This exercise checks whether a target string is a subsequence of another string using stacks.

A subsequence preserves the relative order of characters but does not require them to appear consecutively.

## Method

```java
public static boolean isSubsequence(String s, String target)
```

The method returns:

- `true` if `target` is a subsequence of `s`.
- `false` otherwise.

## Implementation

The solution uses two stacks:

1. `sourceStack` stores the characters of the source string.
2. `targetStack` stores the characters of the target string.

Both strings are pushed from left to right. Their characters are then compared from right to left by popping from the stacks.

When characters match, the target stack advances by popping its top element.

When characters do not match, the source character is skipped.

The target is a subsequence if its stack becomes empty.

## Examples

| Source | Target | Result |
|---|---|---|
| `KOTTAYAM` | `KOTA` | Yes |
| `DATASTRUCTURES` | `DATADATA` | No |
| `DATASTRUCTURES` | `STRE` | Yes |

## Complexity Analysis

Let `n` be the source length and `m` be the target length.

- **Time complexity:** O(n + m).
- **Auxiliary space complexity:** O(n + m).

Each character is pushed once and popped at most once.

## Project Structure

```text
exercise-02-check-for-subsequence/
├── README.md
└── src/
    └── main/
        └── java/
            └── tutorial17/
                └── exercise02checkforsubsequence/
                    ├── StackObj.java
                    ├── SubsequenceChecker.java
                    └── Main.java
```