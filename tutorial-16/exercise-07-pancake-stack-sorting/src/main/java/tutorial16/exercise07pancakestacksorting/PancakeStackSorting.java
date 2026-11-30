package main.java.tutorial16.exercise07pancakestacksorting;

public class PancakeStackSorting {

    public static void stackSort(StackObj s) {

        int n = s.size();

        for (int currentSize = n; currentSize > 1; currentSize--) {

            int maxPosition = findMaxPosition(s, currentSize);

            // Move the largest pancake to the top.
            if (maxPosition > 1) {
                flip(s, maxPosition);
            }

            // Move the largest pancake to its final position.
            flip(s, currentSize);
        }
    }

    private static int findMaxPosition(StackObj s, int size) {

        StackObj temp = new StackObj(size);

        int maxValue = Integer.MIN_VALUE;
        int maxPosition = 1;

        for (int i = 1; i <= size; i++) {

            int value = (Integer) s.pop();

            if (value > maxValue) {
                maxValue = value;
                maxPosition = i;
            }

            temp.push(value);
        }

        // Restore the original stack.
        while (!temp.isEmpty()) {
            s.push(temp.pop());
        }

        return maxPosition;
    }

    private static void flip(StackObj s, int size) {

        StackObj temp = new StackObj(size);

        // Remove the top elements.
        for (int i = 0; i < size; i++) {
            temp.push(s.pop());
        }

        // Push them back in reverse order.
        while (!temp.isEmpty()) {
            s.push(temp.pop());
        }
    }
}
