package main.java.tutorial17.exercise10validprefixexpression;

public class Main {

    public static void main(String[] args) {

        String[] expressions = {
            "* 1 2",
            "+ 5 3",
            "* + 1 2 3",
            "1 2 *",
            "+ 1",
            "+ 1 2 3",
            "* + 1 2",
            "/ * 8 4 2",
            "+ x y",
            "",
            "* 1 abc"
        };

        for (String expression : expressions) {

            boolean valid = PrefixValidator.isValidPrefix(expression);

            System.out.println(
                "\"" + expression + "\" -> "
                + (valid ? "Valid" : "Invalid")
            );
        }
    }
}