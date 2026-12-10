package main.java.tutorial17.exercise01averagegpa;

public class AverageGPA {

    public static double calculateAverage(StackObj s) {

        // Create a temporary stack.
        StackObj temp = new StackObj(s.size());

        double totalGPA = 0.0;
        int count = 0;

        // Process every student.
        while (!s.isEmpty()) {

            // Remove the top student.
            Student student = (Student) s.pop();

            // Add the student's GPA to the total.
            totalGPA += student.getGPA();

            // Count the student.
            count++;

            // Preserve the student in the temporary stack.
            temp.push(student);
        }

        // Restore the original stack.
        while (!temp.isEmpty()) {
            s.push(temp.pop());
        }

        // Handle an empty stack.
        if (count == 0) {
            return 0.0;
        }

        // Calculate and return the average.
        return totalGPA / count;
    }
}
