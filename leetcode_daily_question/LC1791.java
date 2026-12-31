// Date: 2026-12-31
// Problem: 1791. Find Center of Star Graph
// Difficulty: Easy
// Link: https://leetcode.com/problems/find-center-of-star-graph/
//
// Question summary:
// You are given the edges of a star graph with n nodes labelled 1 to n.
// In a star graph, one center node is connected to every other node, and
// there are no other edges. Each edge is given as a pair [u, v]. Return
// the label of the center node.
//
// Examples:
// Example 1:
//   Input: edges = [[1,2],[2,3],[4,2]]
//   Output: 2
// Example 2:
//   Input: edges = [[1,2],[5,1],[1,3],[1,4]]
//   Output: 1
//
// Constraints:
//   3 <= n <= 10^5
//   edges.length == n - 1
//   edges[i].length == 2
//   1 <= u_i, v_i <= n
//   u_i != v_i
//   The given edges represent a valid star graph.
//
// Approach:
// The center is the only node that appears in every edge, so it must
// appear in both of the first two edges. Compare the two endpoints of
// the first edge with the endpoints of the second edge and return the
// one they share. The other endpoint of the first edge is a leaf, so if
// the first endpoint is not shared, the second one is the center.
// This works because n >= 3, so there are at least two edges.
//
// Complexity:
//   Time: O(1) - only the first two edges are looked at.
//   Space: O(1) - no extra data structures.

class Solution {
    public int findCenter(int[][] edges) {
        int a = edges[0][0];
        int b = edges[0][1];
        int c = edges[1][0];
        int d = edges[1][1];

        if (a == c || a == d) {
            return a;
        }
        return b;
    }
}
