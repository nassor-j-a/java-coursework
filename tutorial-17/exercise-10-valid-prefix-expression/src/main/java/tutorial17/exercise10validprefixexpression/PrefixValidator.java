package main.java.tutorial17.exercise10validprefixexpression;

public class PrefixValidator {

    public static boolean isValidPrefix(String expression) {

        if (expression == null || expression.trim().isEmpty()) {
            return false;
        }

        String[] tokens = expression.trim().split("\\s+");

        int slots = 1;

        for (String token : tokens) {

            // The expression is already complete.
            if (slots == 0) {
                return false;
            }

            if (isOperator(token)) {

                // A binary operator requires two operands.
                slots++;

            } else if (isOperand(token)) {

                // An operand fills one required position.
                slots--;

            } else {

                // Invalid token.
                return false;
            }
        }

        return slots == 0;
    }

    private static boolean isOperator(String token) {

        return token.equals("+")
                || token.equals("-")
                || token.equals("*")
                || token.equals("/");
    }

    private static boolean isOperand(String token) {

        // Accepts integers, decimal numbers and variable names.
        return token.matches("-?\\d+(\\.\\d+)?")
                || token.matches("[a-zA-Z][a-zA-Z0-9_]*");
    }
}