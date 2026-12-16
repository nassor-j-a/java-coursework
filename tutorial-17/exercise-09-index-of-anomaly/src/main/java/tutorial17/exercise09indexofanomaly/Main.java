package main.java.tutorial17.exercise09indexofanomaly;

public class Main {

    public static void main(String[] args) {

        String[] expressions = {
            "{[()]}",
            "{[()}}",
            "{[()]}}",
            "{[()]",
            "([)]",
            "][]",
            "()",
            "",
            "{{[]}}",
            "((())"
        };

        for (String expression : expressions) {

            int result = AnomalyDetector.findAnomaly(expression);

            System.out.println(
                expression + " -> " + result
            );
        }
    }
}