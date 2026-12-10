package main.java.tutorial17.exercise01averagegpa;

public class Main {

    public static void main(String[] args) {

        // Create a stack with capacity 5.
        StackObj students = new StackObj(5);

        // Create students.
        Student s1 = new Student("Alice", 3.6);
        Student s2 = new Student("Brian", 3.2);
        Student s3 = new Student("Carol", 3.8);
        Student s4 = new Student("David", 3.4);

        // Push students onto the stack.
        students.push(s1);
        students.push(s2);
        students.push(s3);
        students.push(s4);

        System.out.println("Number of students: " + students.size());

        // Calculate average GPA.
        double average = AverageGPA.calculateAverage(students);

        System.out.printf("Average GPA: %.2f%n", average);

        // Verify that the original stack was restored.
        System.out.println("Stack size after calculation: "
                + students.size());

        System.out.println("\nStudents remaining in the stack:");

        while (!students.isEmpty()) {
            System.out.println(students.pop());
        }
    }
}