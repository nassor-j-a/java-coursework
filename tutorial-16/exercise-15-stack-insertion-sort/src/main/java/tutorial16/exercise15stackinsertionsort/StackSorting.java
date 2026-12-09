package main.java.tutorial16.exercise15stackinsertionsort;

public class StackSorting {

    public static void stackSort(ObjectStack s) {

        // Create two auxiliary stacks.
        int capacity = s.size();

        ObjectStack sorted = new ObjectStack(capacity);
        ObjectStack temp = new ObjectStack(capacity);

        // Process every element from the original stack.
        while (!s.isEmpty()) {

            // Take the next element to insert.
            int current = (Integer) s.pop();

            // Move smaller elements from sorted to temp.
            while (!sorted.isEmpty()
                    && (Integer) sorted.top() < current) {

                temp.push(sorted.pop());
            }

            // Insert the current element.
            sorted.push(current);

            // Restore the temporarily moved elements.
            while (!temp.isEmpty()) {

                sorted.push(temp.pop());
            }
        }

        // Transfer sorted elements to temp.
        while (!sorted.isEmpty()) {

            temp.push(sorted.pop());
        }

        // Transfer them back to the original stack.
        while (!temp.isEmpty()) {

            s.push(temp.pop());
        }
    }
}
