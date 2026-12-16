package main.java.tutorial17.exercise08mysetusingarrays;

public class Main {

    public static void main(String[] args) {

        // Create an empty set.
        MySet set = new MySet();

        System.out.println("Initial set: " + set);
        System.out.println("Is empty? " + set.isEmpty());

        // Insert elements.
        System.out.println("\n--- INSERT OPERATIONS ---");

        set.insert(10);
        set.insert(20);
        set.insert(30);
        set.insert(10); // Duplicate: ignored.

        System.out.println("Set: " + set);
        System.out.println("Cardinality: " + set.cardinality());

        // Check whether elements exist.
        System.out.println("\n--- CONTAINS OPERATIONS ---");

        System.out.println("Contains 20? " + set.contains(20));
        System.out.println("Contains 50? " + set.contains(50));

        // Remove an element.
        System.out.println("\n--- REMOVE OPERATION ---");

        set.remove(20);

        System.out.println("After removing 20: " + set);
        System.out.println("Cardinality: " + set.cardinality());

        // Replace an existing element with a new element.
        System.out.println("\n--- REPLACE: NEW VALUE ---");

        set.replace(10, 50);

        System.out.println("After replacing 10 with 50: " + set);

        // Replace an element with one that already exists.
        System.out.println("\n--- REPLACE: EXISTING VALUE ---");

        set.insert(60);
        set.replace(50, 60);

        System.out.println("After replacing 50 with 60: " + set);

        // Replace an element that does not exist.
        System.out.println("\n--- REPLACE: MISSING VALUE ---");

        set.replace(100, 70);

        System.out.println("After replacing 100 with 70: " + set);

        // Test replacing an element with itself.
        System.out.println("\n--- REPLACE: SAME VALUE ---");

        set.replace(60, 60);

        System.out.println("After replacing 60 with 60: " + set);

        // Final checks.
        System.out.println("\n--- FINAL CHECKS ---");

        System.out.println("Final set: " + set);
        System.out.println("Cardinality: " + set.cardinality());
        System.out.println("Is empty? " + set.isEmpty());
    }
}