# Exercise 4-8: Set Datatype Using Arrays

## Overview

This exercise implements a `MySet` class that stores Integer objects using an array.

A set does not allow duplicate elements. The implementation has a maximum capacity of 100 elements.

## Project Structure

```text
exercise-08-myset-using-arrays/
├── README.md
└── src/
    └── main/
        └── java/
            └── tutorial17/
                └── exercise08mysetusingarrays/
                    ├── MySet.java
                    └── Main.java
```

## Implemented Methods

| Method | Description |
|---|---|
| `MySet()` | Constructs an empty set. |
| `cardinality()` | Returns the number of elements. |
| `insert(int element)` | Inserts an element if it does not already exist. |
| `remove(int element)` | Removes a given element. |
| `contains(int element)` | Checks whether an element exists. |
| `replace(int x, int y)` | Replaces x with y. If x does not exist, inserts y. |
| `isEmpty()` | Checks whether the set is empty. |

Additional methods:

- `indexOf(int element)`: Private helper method that performs linear search.
- `toString()`: Returns a readable representation of the set.

## Implementation Details

- Uses an `Integer[]` array for storage.
- Maximum capacity is 100 elements.
- Does not allow duplicate elements.
- Maintains insertion order for display purposes.
- Removing an element shifts subsequent elements to the left.
- Replacing an element with an existing value removes the original element to prevent duplicates.
- Attempting to insert a new element into a full set throws an `IllegalStateException`.

## Complexity Analysis

| Method | Time Complexity |
|---|---|
| `MySet()` | O(1) |
| `cardinality()` | O(1) |
| `insert()` | O(n) |
| `remove()` | O(n) |
| `contains()` | O(n) |
| `replace()` | O(n) |
| `isEmpty()` | O(1) |
| `indexOf()` | O(n) |
| `toString()` | O(n) |

The set uses O(1) storage because its array has a fixed capacity of 100 elements.

## Compilation and Execution

From the exercise directory:

```bash
javac -d out src/main/java/tutorial17/exercise08mysetusingarrays/*.java
```

Run:

```bash
java -cp out tutorial17.exercise08mysetusingarrays.Main
```

## Testing

The `Main` class tests:

1. Creating an empty set.
2. Inserting elements.
3. Preventing duplicate elements.
4. Checking whether elements exist.
5. Removing elements.
6. Replacing an element with a new value.
7. Replacing an element with a value that already exists.
8. Replacing an element that does not exist.
9. Replacing an element with itself.
10. Checking cardinality and emptiness.