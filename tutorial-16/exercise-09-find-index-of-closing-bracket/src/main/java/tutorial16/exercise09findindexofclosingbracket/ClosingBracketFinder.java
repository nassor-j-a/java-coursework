package main.java.tutorial16.exercise09findindexofclosingbracket;

public class ClosingBracketFinder {

    public static int findClosingBracket(String expression, int startIndex) {

        // Validate the starting index.
        if (expression == null ||
                startIndex < 0 ||
                startIndex >= expression.length() ||
                expression.charAt(startIndex) != '[') {
            return -1;
        }

        StackObj stack = new StackObj(expression.length());

        // Traverse the expression starting from the opening bracket.
        for (int i = startIndex; i < expression.length(); i++) {

            char current = expression.charAt(i);

            if (current == '[') {

                stack.push(current);

            } else if (current == ']') {

                stack.pop();

                // The matching closing bracket has been found.
                if (stack.isEmpty()) {
                    return i;
                }
            }
        }

        // No matching closing bracket was found.
        return -1;
    }
}
