# Exercise 6-2 – University

## Description

This exercise implements a `University` class and uses Java's `PriorityQueue` to prioritise universities according to their rankings.

Universities are ordered using two conditions:

1. A university with a smaller numerical rank receives higher priority.
2. If two universities have the same rank, their names are compared alphabetically.

## Project Structure

```text
exercise-02-university/
├── README.md
└── src/main/java/tutorial19/exercise02university/
    ├── University.java
    └── Main.java
```

## University Class

The `University` class contains:

- `name`: university name.
- `rank`: numerical university ranking.

It implements `Comparable<University>` to define the natural ordering of university objects.

### Comparison Logic

The `compareTo()` method:

1. Compares the numerical ranks.
2. If ranks are equal, compares university names alphabetically.

```java
@Override
public int compareTo(University other) {

    int rankComparison = Integer.compare(this.rank, other.rank);

    if (rankComparison != 0) {
        return rankComparison;
    }

    return this.name.compareToIgnoreCase(other.name);
}
```

## PriorityQueue Implementation

The `Main` class creates:

```java
PriorityQueue<University> universities = new PriorityQueue<>();
```

The queue uses the natural ordering defined by `University.compareTo()`.

### Main Operations

| Method | Purpose |
|---|---|
| `add()` | Inserts a university. |
| `peek()` | Inspects the highest-priority university without removing it. |
| `poll()` | Removes and returns the highest-priority university. |
| `isEmpty()` | Checks whether the queue is empty. |

Repeated calls to `poll()` retrieve universities in priority order.

## Testing

The test driver adds five universities:

- Harvard – Rank 5
- Oxford – Rank 2
- Cambridge – Rank 2
- Stanford – Rank 8
- MIT – Rank 5

Expected priority order:

1. Cambridge – Rank 2
2. Oxford – Rank 2
3. Harvard – Rank 5
4. MIT – Rank 5
5. Stanford – Rank 8

## Complexity Analysis

| Operation | Time Complexity |
|---|---|
| `add()` | O(log n) |
| `peek()` | O(1) |
| `poll()` | O(log n) |
| `isEmpty()` | O(1) |
| Retrieve all elements | O(n log n) |

**Space Complexity:** O(n).

## Compile and Run

From the exercise directory:

```bash
javac -d out src/main/java/tutorial19/exercise02university/*.java
java -cp out tutorial19.exercise02university.Main
```