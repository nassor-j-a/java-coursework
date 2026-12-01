package main.java.tutorial16.exercise08stacksorting;

public class StackSorting {

    public static void stackSort(StackObj s) {

        StackObj temp = new StackObj(s.size());

        while (!s.isEmpty()) {

            int current = (Integer) s.pop();

            // Move larger elements back to the original stack.
            while (!temp.isEmpty() && (Integer) temp.top() < current) {
                s.push(temp.pop());
            }

            temp.push(current);
        }

        // Restore the sorted elements to the original stack.
        while (!temp.isEmpty()) {
            s.push(temp.pop());
        }
    }
}