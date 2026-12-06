# Exercise 3-12: Remove nth Element

## Problem

Implement:

```java
static void removeNth(ArrayStack s, int n)
```

The method removes the nth element from the bottom of a stack.

The remaining elements must retain their original order.

Only stacks may be used to solve the problem. Stack operations must come from the existing `ArrayStack` implementation.

## Example

Original stack:

```text
Bottom -> 10 -> 20 -> 30 -> 40 -> 50 <- Top
```

Call:

```java
removeNth(s, 2);
```

Result:

```text
Bottom -> 10 -> 30 -> 40 -> 50 <- Top
```

The second element from the bottom, `20`, is removed.

## Algorithm

1. Calculate the number of elements above the target using `s.size() - n`.
2. Create a temporary stack.
3. Move all elements above the target into the temporary stack.
4. Pop the target element from the original stack.
5. Transfer the temporary stack back into the original stack.

## Data Structures

- Original `ArrayStack`.
- One temporary `ArrayStack`.

The implementation reuses the `ArrayStack` class from Exercise 3-11. It does not reimplement stack operations.

## Complexity Analysis

Let `k` be the number of elements above the target.

| Operation | Complexity |
|---|---|
| First transfer | O(k) |
| Remove target | O(1) |
| Restore elements | O(k) |
| Overall time | O(k), worst case O(n) |
| Auxiliary space | O(k), worst case O(n) |

## Files

- `RemoveNth.java` – Contains the `removeNth()` method.
- `Main.java` – Tests removal from the bottom, middle and top of the stack.

## Key Concept

A temporary stack allows elements above the target to be removed and restored without changing their original relative order.