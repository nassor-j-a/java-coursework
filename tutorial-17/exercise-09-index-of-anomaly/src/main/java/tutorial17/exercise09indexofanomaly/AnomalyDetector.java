package main.java.tutorial17.exercise09indexofanomaly;

import main.java.tutorial17.exercise02checkforsubsequence.StackObj;

public class AnomalyDetector {

    public static int findAnomaly(String s) {

        if (s == null) {
            throw new IllegalArgumentException("Expression cannot be null.");
        }

        // Stack stores BracketPair objects.
        StackObj stack = new StackObj(s.length());

        // Process the expression from left to right.
        for (int i = 0; i < s.length(); i++) {

            char current = s.charAt(i);

            // If it is an opening bracket, push its pair onto the stack.
            if (isOpeningBracket(current)) {

                stack.push(new BracketPair(current, i));
            }

            // If it is a closing bracket, check its matching opening bracket.
            else if (isClosingBracket(current)) {

                // A closing bracket without an opening bracket is an anomaly.
                if (stack.isEmpty()) {
                    return i;
                }

                // Examine the most recently opened bracket.
                BracketPair pair = (BracketPair) stack.top();

                // Check whether the brackets match.
                if (!matches(pair.getBracket(), current)) {
                    return i;
                }

                // They match, so remove the opening bracket from the stack.
                stack.pop();
            }
        }

        // Check for opening brackets that were never closed.
        if (!stack.isEmpty()) {

            int earliestIndex = Integer.MAX_VALUE;

            while (!stack.isEmpty()) {

                BracketPair pair = (BracketPair) stack.pop();

                if (pair.getIndex() < earliestIndex) {
                    earliestIndex = pair.getIndex();
                }
            }

            return earliestIndex;
        }

        // No anomalies were found.
        return -1;
    }

    // Checks whether a character is an opening bracket.
    private static boolean isOpeningBracket(char c) {

        return c == '(' || c == '[' || c == '{';
    }

    // Checks whether a character is a closing bracket.
    private static boolean isClosingBracket(char c) {

        return c == ')' || c == ']' || c == '}';
    }

    // Checks whether two brackets form a valid pair.
    private static boolean matches(char opening, char closing) {

        return (opening == '(' && closing == ')')
                || (opening == '[' && closing == ']')
                || (opening == '{' && closing == '}');
    }
}