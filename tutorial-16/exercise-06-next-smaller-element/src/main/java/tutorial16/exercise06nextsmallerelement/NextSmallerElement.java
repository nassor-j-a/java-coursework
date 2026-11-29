package main.java.tutorial16.exercise06nextsmallerelement;

import java.util.ArrayDeque;
import java.util.Deque;

public class NextSmallerElement {

    public static int[] findNextSmallerElements(int[] array) {
        int[] result = new int[array.length];

        Deque<Integer> stack = new ArrayDeque<>();

        for (int i = array.length - 1; i >= 0; i--) {

            while (!stack.isEmpty() && stack.peek() >= array[i]) {
                stack.pop();
            }

            if (stack.isEmpty()) {
                result[i] = -1;
            } else {
                result[i] = stack.peek();
            }

            stack.push(array[i]);
        }

        return result;
    }
}