import java.util.Arrays;

/*
 * LeetCode Daily Question - 29 December 2026
 * 3530. Maximum Profit from Valid Topological Order in DAG (Hard)
 * Editorial: https://leetcode.com/problems/maximum-profit-from-valid-topological-order-in-dag/editorial/
 *
 * AI-generated study solution. Solve the question yourself first, then use
 * this file to verify your approach and answer.
 *
 * Question summary (in my own words):
 * You are given a directed acyclic graph with n nodes labelled 0 to n - 1.
 * An edge [u, v] means node u must be processed before node v.
 * Each node has a score. If a node is processed at 1-based position p,
 * it earns score[node] * p profit.
 * Choose a valid topological order of all nodes that gives the maximum
 * total profit, and return that maximum profit.
 *
 * Example 1:
 * Input:  n = 2, edges = [[0, 1]], score = [2, 3]
 * Output: 8
 * Explanation: The only valid order is [0, 1].
 * Profit = 2 * 1 + 3 * 2 = 8.
 *
 * Example 2:
 * Input:  n = 3, edges = [[0, 1], [0, 2]], score = [1, 6, 3]
 * Output: 25
 * Explanation: The best valid order is [0, 2, 1].
 * Profit = 1 * 1 + 3 * 2 + 6 * 3 = 25.
 *
 * Constraints:
 * 1 <= n == score.length <= 22
 * 1 <= score[i] <= 10^5
 * 0 <= edges.length <= n * (n - 1) / 2
 * edges[i] = [u, v] is a directed edge from u to v
 * 0 <= u, v < n
 * u != v
 * The graph is guaranteed to be a DAG.
 * There are no duplicate edges.
 *
 * Approach: Bitmask DP over subsets
 * n is at most 22, so every set of processed nodes fits in a bitmask.
 * pre[v] stores the bitmask of nodes that must come before v.
 * dp[mask] stores the maximum profit after processing exactly the nodes
 * whose bits are set in mask.
 * From a reachable mask, node v can be processed next only when v is not
 * in mask and all its prerequisites are in mask:
 *     (mask & pre[v]) == pre[v]
 * Its position is bitCount(mask) + 1, so the transition is:
 *     dp[mask | (1 << v)] =
 *         max(dp[mask | (1 << v)], dp[mask] + score[v] * position)
 * The answer is dp[(1 << n) - 1], where every node is processed.
 *
 * Time complexity:  O(n * 2^n)
 * Space complexity: O(2^n)
 *
 * Note for LeetCode: this whole file can be pasted into the LeetCode
 * editor. It contains only the import, these comments, and class Solution.
 * For running locally in IntelliJ IDEA, use the separate standalone file:
 * MaximumProfitFromValidTopologicalOrderInDAGMain.java
 */
class Solution {

    public int maxProfit(int n, int[][] edges, int[] score) {
        int[] pre = new int[n];

        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];
            pre[v] |= 1 << u;
        }

        int totalMasks = 1 << n;
        int[] dp = new int[totalMasks];
        Arrays.fill(dp, -1);
        dp[0] = 0;

        for (int mask = 0; mask < totalMasks; mask++) {
            if (dp[mask] < 0) {
                continue;
            }

            int position = Integer.bitCount(mask) + 1;

            for (int v = 0; v < n; v++) {
                if ((mask & (1 << v)) != 0) {
                    continue;
                }
                if ((mask & pre[v]) != pre[v]) {
                    continue;
                }

                int nextMask = mask | (1 << v);
                dp[nextMask] = Math.max(
                        dp[nextMask],
                        dp[mask] + score[v] * position
                );
            }
        }

        return dp[totalMasks - 1];
    }
}
