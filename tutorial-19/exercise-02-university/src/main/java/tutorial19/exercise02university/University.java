package main.java.tutorial19.exercise02university;

public class University implements Comparable<University> {

    private String name;
    private int rank;

    // Constructor
    public University(String name, int rank) {

        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("University name cannot be empty.");
        }

        if (rank <= 0) {
            throw new IllegalArgumentException("Rank must be positive.");
        }

        this.name = name;
        this.rank = rank;
    }

    // Getters
    public String getName() {
        return name;
    }

    public int getRank() {
        return rank;
    }

    // Compare universities by rank, then alphabetically by name
    @Override
    public int compareTo(University other) {

        // Compare ranks first
        int rankComparison = Integer.compare(this.rank, other.rank);

        if (rankComparison != 0) {
            return rankComparison;
        }

        // If ranks are equal, compare names alphabetically
        return this.name.compareToIgnoreCase(other.name);
    }

    // Display university details
    @Override
    public String toString() {
        return name + " (Rank: " + rank + ")";
    }
}