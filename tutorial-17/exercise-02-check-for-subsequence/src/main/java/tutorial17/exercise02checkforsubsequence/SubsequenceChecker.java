package main.java.tutorial17.exercise02checkforsubsequence;

public class SubsequenceChecker {

    public static boolean isSubsequence(String s, String target) {

        // Handle null inputs.
        if (s == null || target == null) {
            return false;
        }

        // An empty target is a subsequence of every string.
        if (target.isEmpty()) {
            return true;
        }

        // A longer target cannot be a subsequence.
        if (target.length() > s.length()) {
            return false;
        }

        // Create two stacks.
        StackObj sourceStack = new StackObj(s.length());
        StackObj targetStack = new StackObj(target.length());

        // Push source characters.
        for (int i = 0; i < s.length(); i++) {
            sourceStack.push(s.charAt(i));
        }

        // Push target characters.
        for (int i = 0; i < target.length(); i++) {
            targetStack.push(target.charAt(i));
        }

        // Match characters from right to left.
        while (!sourceStack.isEmpty() && !targetStack.isEmpty()) {

            char sourceChar = (Character) sourceStack.pop();
            char targetChar = (Character) targetStack.top();

            if (sourceChar == targetChar) {

                // A target character has been matched.
                targetStack.pop();
            }
        }

        // All target characters must have been matched.
        return targetStack.isEmpty();
    }
}
