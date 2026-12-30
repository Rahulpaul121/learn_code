package array;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/*
 * LeetCode 2053. Kth Distinct String in an Array (Easy)
 * Date: 2026-12-30
 *
 * How to run in IntelliJ IDEA:
 * Put this file in the src folder of your IntelliJ project, then
 * run the main method using the green arrow next to main, or
 * press Shift + F10.
 */
public class LC2053Main {

    public static String kthDistinct(String[] arr, int k) {
        Map<String, Integer> freq = new HashMap<>();
        for (String s : arr) {
            freq.put(s, freq.getOrDefault(s, 0) + 1);
        }

        for (String s : arr) {
            if (freq.get(s) == 1) {
                k--;
                if (k == 0) {
                    return s;
                }
            }
        }
        return "";
    }

    private static void check(String[] arr, int k, String expected) {
        String actual = kthDistinct(arr, k);
        boolean pass = actual.equals(expected);
        System.out.println("arr = " + Arrays.toString(arr) + ", k = " + k);
        System.out.println("  Actual:   \"" + actual + "\"");
        System.out.println("  Expected: \"" + expected + "\"");
        System.out.println("  " + (pass ? "PASS" : "FAIL"));
    }

    public static void main(String[] args) {
        // Example 1
        check(new String[]{"d", "b", "c", "b", "c", "a"}, 2, "a");

        // Example 2
        check(new String[]{"aaa", "aa", "a"}, 1, "aaa");

        // Example 3
        check(new String[]{"a", "b", "a"}, 3, "");

        // Edge case: single element, k = 1
        check(new String[]{"x"}, 1, "x");

        // Edge case: no distinct strings at all
        check(new String[]{"a", "a", "b", "b"}, 1, "");

        // Edge case: distinct string is at the very end
        check(new String[]{"a", "a", "b", "b", "z"}, 1, "z");
    }
}
