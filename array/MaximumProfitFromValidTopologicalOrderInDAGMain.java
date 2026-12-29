package array;
import java.util.Arrays;


/*
 * Standalone IntelliJ IDEA version
 * LeetCode 3530. Maximum Profit from Valid Topological Order in DAG
 *
 * How to run:
 * 1. Put this file in your IntelliJ project's src folder.
 * 2. Open the file.
 * 3. Click the green Run arrow beside the main method,
 *    or press Shift + F10.
 *
 * Expected output:
 * Example 1: 8 (expected 8) - PASS
 * Example 2: 25 (expected 25) - PASS
 * Single node: 7 (expected 7) - PASS
 */
public class MaximumProfitFromValidTopologicalOrderInDAGMain {

    public static int maxProfit(int n, int[][] edges, int[] score) {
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

    private static void check(String name, int actual, int expected) {
        String status = actual == expected ? "PASS" : "FAIL";
        System.out.println(
                name + ": " + actual
                        + " (expected " + expected + ") - " + status
        );
    }

    public static void main(String[] args) {
        check(
                "Example 1",
                maxProfit(
                        2,
                        new int[][]{{0, 1}},
                        new int[]{2, 3}
                ),
                8
        );

        check(
                "Example 2",
                maxProfit(
                        3,
                        new int[][]{{0, 1}, {0, 2}},
                        new int[]{1, 6, 3}
                ),
                25
        );

        check(
                "Single node",
                maxProfit(
                        1,
                        new int[][]{},
                        new int[]{7}
                ),
                7
        );
    }
}
