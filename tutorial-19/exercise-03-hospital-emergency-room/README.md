# Exercise 6-3 – Hospital Emergency Room

## Description

This exercise implements a hospital emergency room scheduling system using Java's `PriorityQueue`.

Patients are scheduled according to the severity of their medical cases.

A smaller severity number represents a more critical case and receives higher priority.

When two patients have the same severity, the patient who arrived first receives priority.

## Project Structure

```text
exercise-03-hospital-emergency-room/
├── README.md
└── src/main/java/tutorial19/exercise03hospitalemergencyroom/
    ├── Patient.java
    ├── EmergencyRoom.java
    └── Main.java
```

## Patient Class

The `Patient` class represents an individual patient.

Attributes:

- `name`: patient's name.
- `severity`: numerical severity of the medical case.
- `arrivalOrder`: sequence number used to break ties between patients with equal severity.

The class implements `Comparable<Patient>`.

### Comparison Rules

1. Compare patients by severity in ascending numerical order.
2. If severity is equal, compare arrival order.
3. Earlier arrivals receive priority when severity is equal.

## EmergencyRoom Class

The `EmergencyRoom` class maintains a `PriorityQueue<Patient>`.

### Implemented Methods

| Method | Description |
|---|---|
| `newPatient(String n, int p)` | Creates and schedules a new patient. |
| `nextPatient()` | Returns and removes the highest-priority patient. |
| `isEmpty()` | Checks whether patients are waiting. |
| `numberOfPatients()` | Returns the number of waiting patients. |

If the emergency room is empty, `nextPatient()` returns `null`.

## Testing

The test driver registers five patients:

- Ahmed – Severity 4
- Sara – Severity 1
- Omar – Severity 3
- Mona – Severity 6
- Youssef – Severity 3

Expected service order:

1. Sara – Severity 1
2. Omar – Severity 3
3. Youssef – Severity 3
4. Ahmed – Severity 4
5. Mona – Severity 6

Omar enters before Youssef because both have the same severity, but Omar arrived first.

## Complexity Analysis

| Operation | Time Complexity |
|---|---|
| `newPatient()` | O(log n) |
| `nextPatient()` | O(log n) |
| `isEmpty()` | O(1) |
| `numberOfPatients()` | O(1) |
| `compareTo()` | O(1) |

**Space Complexity:** O(n), where n is the number of waiting patients.

## Compile and Run

From the exercise directory:

```bash
javac -d out src/main/java/tutorial19/exercise03hospitalemergencyroom/*.java
java -cp out tutorial19.exercise03hospitalemergencyroom.Main
```