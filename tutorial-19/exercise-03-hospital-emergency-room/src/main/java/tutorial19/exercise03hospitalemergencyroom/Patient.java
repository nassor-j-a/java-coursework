package main.java.tutorial19.exercise03hospitalemergencyroom;

public class Patient implements Comparable<Patient> {

    private String name;
    private int severity;
    private long arrivalOrder;

    // Constructor
    public Patient(String name, int severity, long arrivalOrder) {

        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Patient name cannot be empty.");
        }

        if (severity <= 0) {
            throw new IllegalArgumentException("Severity must be positive.");
        }

        this.name = name;
        this.severity = severity;
        this.arrivalOrder = arrivalOrder;
    }

    // Getters
    public String getName() {
        return name;
    }

    public int getSeverity() {
        return severity;
    }

    // Compare patients by severity, then arrival order
    @Override
    public int compareTo(Patient other) {

        int severityComparison =
                Integer.compare(this.severity, other.severity);

        if (severityComparison != 0) {
            return severityComparison;
        }

        // If severity is equal, earlier arrival comes first
        return Long.compare(this.arrivalOrder, other.arrivalOrder);
    }

    // Display patient details
    @Override
    public String toString() {
        return name + " (Severity: " + severity + ")";
    }
}
