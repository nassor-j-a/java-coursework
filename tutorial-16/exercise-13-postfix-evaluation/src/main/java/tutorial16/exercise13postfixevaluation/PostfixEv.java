package main.java.tutorial16.exercise13postfixevaluation;

public class PostfixEv {

    public static int evaluate(String s) {

        // Split the expression into space-separated tokens.
        String[] tokens = s.trim().split("\\s+");

        // Create a stack large enough to hold all tokens.
        ArrayStack stack = new ArrayStack(tokens.length);

        // Process each token from left to right.
        for (String token : tokens) {

            // If the token is a single digit, push it onto the stack.
            if (token.length() == 1 && Character.isDigit(token.charAt(0))) {

                int number = Integer.parseInt(token);
                stack.push(number);

            } else {

                // Pop the right operand first.
                int right = stack.pop();

                // Pop the left operand second.
                int left = stack.pop();

                int result = 0;

                // Perform the operation.
                switch (token) {

                    case "+":
                        result = left + right;
                        break;

                    case "-":
                        result = left - right;
                        break;

                    case "*":
                        result = left * right;
                        break;

                    case "/":
                        result = left / right;
                        break;

                    default:
                        throw new IllegalArgumentException(
                            "Invalid operator: " + token
                        );
                }

                // Push the result back onto the stack.
                stack.push(result);
            }
        }

        // The final result is the only remaining stack element.
        return stack.pop();
    }
}