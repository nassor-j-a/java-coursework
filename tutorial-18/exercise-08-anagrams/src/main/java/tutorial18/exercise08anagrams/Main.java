package main.java.tutorial18.exercise08anagrams;

public class Main {

    public static void main(String[] args) {

        // Test 1: Anagrams.
        test("post", "stop");

        // Test 2: Anagrams with repeated characters.
        test("listen", "silent");

        // Test 3: Not anagrams.
        test("hello", "world");

        // Test 4: Different lengths.
        test("cat", "cats");

        // Test 5: Same characters in the same order.
        test("java", "java");

        // Test 6: Repeated characters with different arrangements.
        test("aabbcc", "abcabc");

        // Test 7: Empty strings.
        test("", "");

        // Test 8: Case sensitivity.
        test("Post", "stop");

        // Test 9: Different character frequencies.
        test("aabb", "abbb");

        // Test 10: Spaces are treated as characters.
        test("a b", "b a");
    }


    public static void test(String a, String b) {

        System.out.println(
            "\"" + a + "\" and \"" + b + "\" -> "
            + Anagrams.anagrams(a, b)
        );
    }
}