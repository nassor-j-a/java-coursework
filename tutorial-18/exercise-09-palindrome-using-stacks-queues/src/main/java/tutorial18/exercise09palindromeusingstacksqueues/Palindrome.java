package main.java.tutorial18.exercise09palindromeusingstacksqueues;

import main.java.tutorial18.exercise01reversequeue.Stack;
import main.java.tutorial18.exercise01reversequeue.Queue;

public class Palindrome {

    public static boolean isPalindrome(String phrase) {

        if (phrase == null) {
            return false;
        }

        // Convert to lowercase and remove spaces and punctuation.
        String cleaned = phrase.replaceAll("[^a-zA-Z0-9]", "")
                               .toLowerCase();

        int n = cleaned.length();

        // Create a stack and a queue.
        Stack stack = new Stack(Math.max(1, n));
        Queue queue = new Queue(Math.max(1, n));

        // Find the middle of the string.
        int firstHalfEnd = n / 2;
        int secondHalfStart = (n + 1) / 2;

        // Push the first half onto the stack.
        for (int i = 0; i < firstHalfEnd; i++) {
            stack.push(cleaned.charAt(i));
        }

        // Enqueue the second half into the queue.
        for (int i = secondHalfStart; i < n; i++) {
            queue.enqueue(cleaned.charAt(i));
        }

        // Compare characters from opposite ends.
        while (!stack.isEmpty() && !queue.isEmpty()) {

            char stackCharacter = (Character) stack.pop();
            char queueCharacter = (Character) queue.dequeue();

            if (stackCharacter != queueCharacter) {
                return false;
            }
        }

        return true;
    }
}