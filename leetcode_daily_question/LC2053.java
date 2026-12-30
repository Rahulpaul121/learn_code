package leetcode_daily_question;

import java.util.HashMap;
import java.util.Map;

/*
 * Date: 2026-12-30
 * Problem: 2053. Kth Distinct String in an Array
 * Difficulty: Easy
 * Link: https://leetcode.com/problems/kth-distinct-string-in-an-array/?envType=daily-question&envId=2026-12-30
 *
 * Question summary:
 * Given a string array arr and an integer k, look only at the strings
 * that appear exactly once in arr, keeping the order in which they
 * appear. Return the k-th such string. If there are fewer than k
 * strings that appear exactly once, return an empty string.
 *
 * Examples:
 * Example 1:
 *   Input: arr = ["d","b","c","b","c","a"], k = 2
 *   Output: "a"
 *   Explanation: The strings appearing exactly once are "d" (1st)
 *   and "a" (2nd), so the answer for k = 2 is "a".
 *
 * Example 2:
 *   Input: arr = ["aaa","aa","a"], k = 1
 *   Output: "aaa"
 *   Explanation: Every string appears exactly once, so the 1st
 *   one, "aaa", is returned.
 *
 * Example 3:
 *   Input: arr = ["a","b","a"], k = 3
 *   Output: ""
 *   Explanation: Only "b" appears exactly once, which is fewer
 *   than 3, so an empty string is returned.
 *
 * Constraints:
 *   1 <= k <= arr.length <= 1000
 *   1 <= arr[i].length <= 5
 *   arr[i] consists of lowercase English letters.
 *
 * Approach:
 * First pass: count how many times each string occurs using a
 * HashMap. Second pass: walk through arr in its original order,
 * and each time a string has a count of exactly 1, decrease k.
 * When k reaches 0, that string is the answer. If the second
 * pass ends without k reaching 0, return "".
 *
 * Time complexity: O(n), where n = arr.length. Two linear passes.
 * Space complexity: O(n) for the frequency map in the worst case.
 */
class Solution {
    public String kthDistinct(String[] arr, int k) {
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
}
