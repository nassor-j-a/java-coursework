# Exercise 4-4: Browsing History

## Objective

Implement a browsing history datatype that stores URLs, their last visited dates, and their visit frequencies.

The implementation must meet the specified time complexities while using only one type of data structure and no more than two instances of that type.

## Data Structure

The implementation uses Java's `LinkedList<Link>`.

A doubly linked list supports:
- Constant-time removal of the last element.
- Constant-time retrieval of the number of elements.
- Linear-time traversal for searching and date-based removal.

Only one `LinkedList` instance is used.

## Link Class

Each `Link` stores:
- `url`: The website address.
- `date`: The last visited date in `yyyy-MM-dd` format.
- `frequency`: The number of visits.

When an existing URL is added, its frequency increases and its date is updated. A new URL starts with frequency 1.

## Implemented Methods

| Method | Description | Complexity |
|---|---|---:|
| `add(String url)` | Adds a URL or updates an existing entry | O(n) |
| `removeLast()` | Removes the latest distinct URL entry | O(1) |
| `removeLast(String date)` | Removes all entries matching a date | O(n) |
| `getNumberOfLinks()` | Returns the number of distinct URLs | O(1) |
| `search()` | Returns the URL with the highest frequency | O(n) |

If multiple URLs have the same highest frequency, the first encountered URL is returned. An empty history returns `null` from `search()`.

## Files

- `Link.java` – Represents a browsing history entry.
- `BrowsingHistory.java` – Implements the browsing history operations.
- `Main.java` – Tests the implemented methods.

## Complexity

- Time complexity: O(n) for the linear operations and O(1) for the constant-time operations.
- Space complexity: O(n), where n is the number of distinct URLs.

## Compile and Run

From the exercise directory:

```bash
javac -d out src/main/java/tutorial17/exercise04browsinghistory/*.java
```

Run:

```bash
java -cp out tutorial17.exercise04browsinghistory.Main
```