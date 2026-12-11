package main.java.tutorial17.exercise03infixtopostfix;

import main.java.tutorial17.exercise02checkforsubsequence.StackObj;

public class InfixToPostfix {

    public static String infixToPostfix(String infix) {

        if (infix == null) {
            throw new IllegalArgumentException("Expression cannot be null.");
        }

        StringBuilder postfix = new StringBuilder();

        StackObj stack = new StackObj(infix.length());

        for (int i = 0; i < infix.length(); i++) {

            char current = infix.charAt(i);

            // Step 1: If the character is a digit, add it to the output.
            if (Character.isDigit(current)) {

                postfix.append(current);
            }

            // Step 2: If the character is an operator.
            else if (current == '+' || current == '*') {

                // Pop operators with equal or higher precedence.
                while (!stack.isEmpty()
                        && precedence((Character) stack.top()) >= precedence(current)) {

                    postfix.append((Character) stack.pop());
                }

                // Push the current operator.
                stack.push(current);
            }

            else {
                throw new IllegalArgumentException(
                        "Invalid character: " + current);
            }
        }

        // Step 3: Pop all remaining operators.
        while (!stack.isEmpty()) {

            postfix.append((Character) stack.pop());
        }

        return postfix.toString();
    }

    // Returns the precedence of an operator.
    private static int precedence(char operator) {

        if (operator == '*') {
            return 2;
        }

        if (operator == '+') {
            return 1;
        }

        return 0;
    }
}