package main.java.tutorial16.exercise10cubegame;

public class CubeGame {

    public static boolean check(ArrayStack x) {

        int n = x.size();

        int half = n / 2;

        int topSum = 0;
        int bottomSum = 0;

        ArrayStack temp = new ArrayStack(Math.max(1, n));

        // Calculate the sum of the top half.
        for (int i = 0; i < half; i++) {

            int value = (Integer) x.pop();

            topSum += value;

            temp.push(value);
        }

        // Ignore the middle element if the size is odd.
        if (n % 2 != 0) {

            int middle = (Integer) x.pop();

            temp.push(middle);
        }

        // Calculate the sum of the bottom half.
        for (int i = 0; i < half; i++) {

            int value = (Integer) x.pop();

            bottomSum += value;

            temp.push(value);
        }

        // Restore the original stack.
        while (!temp.isEmpty()) {

            x.push(temp.pop());
        }

        return topSum == bottomSum;
    }
}