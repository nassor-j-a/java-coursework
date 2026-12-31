package main.java.tutorial19.exercise02university;

import java.util.PriorityQueue;

public class Main {

    public static void main(String[] args) {

        // Create a PriorityQueue of University objects
        PriorityQueue<University> universities = new PriorityQueue<>();

        // Add universities in an unsorted order
        universities.add(new University("Harvard", 5));
        universities.add(new University("Oxford", 2));
        universities.add(new University("Cambridge", 2));
        universities.add(new University("Stanford", 8));
        universities.add(new University("MIT", 5));

        // Display the university with the highest priority
        System.out.println("University with highest priority:");
        System.out.println(universities.peek());

        // Display all universities in priority order
        System.out.println("\nUniversities in priority order:");

        while (!universities.isEmpty()) {

            University university = universities.poll();

            System.out.println(university);
        }

        // Check whether the queue is empty
        System.out.println("\nIs the PriorityQueue empty? "
                + universities.isEmpty());
    }
}