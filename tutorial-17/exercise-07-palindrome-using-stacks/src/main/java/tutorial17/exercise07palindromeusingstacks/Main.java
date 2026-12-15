package main.java.tutorial17.exercise07palindromeusingstacks;

public class Main {

    public static void main(String[] args) {

        String[] examples = {
            "Mom",
            "Radar",
            "Race car",
            "Dennis sinned",
            "Murder for a jar of red rum",
            "Are we not drawn onward we few drawn onward to new era",
            "Hello",
            "Java",
            "Noon",
            "A"
        };

        for (String phrase : examples) {

            boolean result = PalindromeChecker.isPalindrome(phrase);

            System.out.println(
                    phrase + " -> " + result);
        }
    }
}