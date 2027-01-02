// Date: 2027-01-02
// Problem: 1796. Second Largest Digit in a String
// Difficulty: Easy
// Link: https://leetcode.com/problems/second-largest-digit-in-a-string/
//
// Question summary:
// You are given a string s made of lowercase English letters and
// digits. Look only at the digit characters. Repeated digits count
// only once. Return the second largest distinct digit that appears
// in s as an integer. If there are fewer than two different digits,
// return -1.
//
// Examples:
// Example 1:
//   Input: s = "dfa12321afd"
//   Output: 2
//   Explanation: The distinct digits are 1, 2 and 3. The largest is
//   3 and the second largest is 2.
// Example 2:
//   Input: s = "abc1111"
//   Output: -1
//   Explanation: The only distinct digit is 1, so there is no second
//   largest digit.
//
// Constraints:
//   1 <= s.length <= 500
//   s consists of only lowercase English letters and digits.
//
// Approach:
// Scan the string once and track the largest digit seen so far and
// the second largest distinct digit seen so far, both starting at
// -1. Ignore letters. For each digit d:
//   - if d is greater than the largest, the old largest becomes the
//     second largest, and d becomes the new largest;
//   - otherwise, if d is smaller than the largest but greater than
//     the second largest, d becomes the second largest.
// A digit equal to the largest changes nothing, which keeps repeats
// from counting as the second largest. At the end, return the
// second largest; it is still -1 when fewer than two distinct
// digits were found.
//
// Complexity:
//   Time: O(n) - each character of s is checked once.
//   Space: O(1) - only two variables are stored.

class Solution {
    public int secondHighest(String s) {
        int largest = -1;
        int second = -1;

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c < '0' || c > '9') {
                continue;
            }
            int d = c - '0';
            if (d > largest) {
                second = largest;
                largest = d;
            } else if (d < largest && d > second) {
                second = d;
            }
        }
        return second;
    }
}
