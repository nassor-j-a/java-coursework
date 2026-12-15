# Exercise 4-7: Palindrome Using Stacks

## Objective

Implement a palindrome detector using one stack.

A palindrome is a word or sentence that reads the same forwards and backwards.

The implementation ignores uppercase and lowercase differences and removes whitespace before checking.

## Approach

The algorithm uses Java's standard `Stack<Character>`.

1. Remove whitespace from the input phrase.
2. Convert the phrase to lowercase.
3. Push the first half of the characters onto the stack.
4. Skip the middle character if the phrase has an odd length.
5. Compare the remaining characters with characters popped from the stack.
6. Return `true` if all characters match; otherwise, return `false`.

## Examples

| Input | Result |
|---|---|
| Mom | true |
| Radar | true |
| Race car | true |
| Dennis sinned | true |
| Murder for a jar of red rum | true |
| Hello | false |
| Java | false |

## Files

- `PalindromeChecker.java` – Contains the `isPalindrome()` method.
- `Main.java` – Tests palindrome and non-palindrome phrases.

## Complexity Analysis

Let `n` represent the number of characters in the input phrase.

- Time Complexity: O(n)
- Auxiliary Space Complexity: O(n)

The algorithm uses one stack to store the first half of the cleaned phrase.

## Compile and Run

From the exercise directory:

```bash
javac -d out src/main/java/tutorial17/exercise07palindromeusingstacks/*.java
```

Run:

```bash
java -cp out tutorial17.exercise07palindromeusingstacks.Main
```