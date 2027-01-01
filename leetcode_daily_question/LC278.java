// Date: 2027-01-01
// Problem: 278. First Bad Version
// Difficulty: Easy
// Link: https://leetcode.com/problems/first-bad-version/
//
// Question summary:
// There are n versions of a product, numbered 1 to n. At some point a
// bad version was released, and every version after it is also bad.
// You are given an API isBadVersion(version) that tells whether a
// version is bad. Find the first bad version, calling the API as few
// times as possible. In the examples, "bad" is the hidden first bad
// version that the API is based on; it is not passed to your method.
//
// Examples:
// Example 1:
//   Input: n = 5, bad = 4
//   Output: 4
//   Explanation: isBadVersion(3) is false, isBadVersion(5) is true,
//   isBadVersion(4) is true, so 4 is the first bad version.
// Example 2:
//   Input: n = 1, bad = 1
//   Output: 1
//
// Constraints:
//   1 <= bad <= n <= 2^31 - 1
//
// Approach:
// The versions look like good, good, ..., bad, bad, ... with one
// switch point, so binary search finds that point. Keep a range
// [lo, hi] that must contain the first bad version. Check the middle:
// if it is bad, the first bad version is at mid or earlier, so set
// hi = mid; if it is good, the first bad version is after mid, so set
// lo = mid + 1. When lo == hi, that version is the answer. Writing
// mid as lo + (hi - lo) / 2 avoids overflow when n is near 2^31 - 1.
//
// Complexity:
//   Time: O(log n) - the range halves each step, so about log n API calls.
//   Space: O(1) - only a few variables.

/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        int lo = 1;
        int hi = n;

        while (lo < hi) {
            int mid = lo + (hi - lo) / 2;
            if (isBadVersion(mid)) {
                hi = mid;
            } else {
                lo = mid + 1;
            }
        }
        return lo;
    }
}
