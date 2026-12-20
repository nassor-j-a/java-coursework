package main.java.tutorial18.exercise03prefixevaluation;

import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.Queue;

public class PrefixEvaluation {

    public static int evaluate(String exp) {

        if (exp == null || exp.trim().isEmpty()) {
            throw new IllegalArgumentException("Expression cannot be empty.");
        }

        // Split the expression into individual tokens.
        String[] tokens = exp.trim().split("\\s+");

        // Create a queue of String objects.
        Queue<String> queue = new ArrayDeque<>();

        // Insert all tokens into the queue.
        for (String token : tokens) {
            queue.add(token);
        }

        int rotations = 0;

        // Continue until only one element remains.
        while (queue.size() > 1) {

            String front = queue.peek();

            // Check if the front element is an operator.
            if (isOperator(front)) {

                // Inspect the next two elements without removing them.
                Iterator<String> iterator = queue.iterator();

                iterator.next(); // Skip the operator.

                String firstOperand = iterator.next();
                String secondOperand = iterator.next();

                // Check if both following elements are operands.
                if (isNumber(firstOperand) && isNumber(secondOperand)) {

                    // Remove the operator and its two operands.
                    String operator = queue.remove();
                    int first = Integer.parseInt(queue.remove());
                    int second = Integer.parseInt(queue.remove());

                    // Evaluate the operation.
                    int result = calculate(operator, first, second);

                    // Insert the result at the rear.
                    queue.add(String.valueOf(result));

                    // A reduction has taken place.
                    rotations = 0;

                } else {

                    // The operator cannot be evaluated yet.
                    // Move it from the front to the rear.
                    queue.remove();
                    queue.add(front);

                    rotations++;
                }

            } else {

                // The front element is an operand.
                // Move it to the rear.
                queue.remove();
                queue.add(front);

                rotations++;
            }

            // If a complete pass produces no reduction,
            // the expression is invalid.
            if (rotations >= queue.size()) {
                throw new IllegalArgumentException(
                    "Invalid prefix expression."
                );
            }
        }

        // The final remaining element is the answer.
        return Integer.parseInt(queue.remove());
    }


    // Checks whether a token is an operator.
    private static boolean isOperator(String token) {

        return token.equals("+") ||
               token.equals("-") ||
               token.equals("*") ||
               token.equals("/");
    }


    // Checks whether a token represents an integer.
    private static boolean isNumber(String token) {

        try {
            Integer.parseInt(token);
            return true;

        } catch (NumberFormatException e) {
            return false;
        }
    }


    // Performs the requested arithmetic operation.
    private static int calculate(String operator, int a, int b) {

        switch (operator) {

            case "+":
                return a + b;

            case "-":
                return a - b;

            case "*":
                return a * b;

            case "/":
                if (b == 0) {
                    throw new ArithmeticException("Division by zero.");
                }
                return a / b;

            default:
                throw new IllegalArgumentException("Unknown operator.");
        }
    }
}