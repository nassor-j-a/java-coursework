package main.java.tutorial17.exercise07palindromeusingstacks;

import java.util.Stack;

public class PalindromeChecker {

    public static boolean isPalindrome(String phrase) {

        // Handle null input.
        if (phrase == null) {
            return false;
        }

        // Step 1: Ignore whitespace and convert to lowercase.
        String cleaned = phrase.replaceAll("\\s+", "").toLowerCase();

        int length = cleaned.length();

        // Step 2: Create one stack.
        Stack<Character> stack = new Stack<>();

        // Step 3: Push the first half into the stack.
        for (int i = 0; i < length / 2; i++) {

            stack.push(cleaned.charAt(i));
        }

        // Step 4: Skip the middle character if length is odd.
        int start = (length + 1) / 2;

        // Step 5: Compare the second half with the stack.
        for (int i = start; i < length; i++) {

            char current = cleaned.charAt(i);

            char popped = stack.pop();

            if (current != popped) {

                return false;
            }
        }

        // Step 6: All characters matched.
        return true;
    }
}