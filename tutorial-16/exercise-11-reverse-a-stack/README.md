# Exercise 3-11: Reverse a Stack

## Problem

Reverse the contents of an array-based stack.

The exercise requires four implementations:

1. An internal instance method inside `ArrayStack`.
2. `reverse1(ArrayStack s)`: Returns a reversed stack and may destroy the original.
3. `reverse2(ArrayStack s)`: Returns a reversed stack and restores the original.
4. `reverse3(ArrayStack s)`: Reverses the original stack in place.

## Example

Original stack:

```text
Bottom -> 10 -> 20 -> 30 -> 40 <- Top
```

Reversed stack:

```text
Bottom -> 40 -> 30 -> 20 -> 10 <- Top
```

## Implementation

### Internal reverse()

The instance method uses two temporary stacks to reverse the original stack.

### reverse1()

Transfers all elements from the original stack into a new stack.

The original stack becomes empty.

### reverse2()

Creates a reversed stack while using a temporary stack to restore the original.

The original stack retains its initial contents and order.

### reverse3()

Uses two temporary stacks to reverse the original stack directly.

The method does not return a new stack.

## Complexity Analysis

Let `n` be the number of stack elements.

| Method | Time | Auxiliary Space |
|---|---|---|
| Internal reverse() | O(n) | O(n) |
| reverse1() | O(n) | O(n) |
| reverse2() | O(n) | O(n) |
| reverse3() | O(n) | O(n) |

All four methods run in linear time because each element is transferred a constant number of times.

## Files

- `ArrayStack.java` – Array-based stack implementation and internal reversal.
- `StackReversals.java` – Three external reversal methods.
- `Main.java` – Tests all four reversal methods.

## Key Concepts

- Stack LIFO behaviour.
- `push()` and `pop()` operations.
- Reversing a stack using temporary stacks.
- Internal versus external methods.
- Preserving or modifying the original stack.