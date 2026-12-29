
class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {

        int total = 1 << n;

        long[] dp = new long[total];

        int[] prerequisites = new int[n];

        for (int[] edge : edges) {
            prerequisites[edge[1]] |= (1 << edge[0]);
        }

        java.util.Arrays.fill(dp, Long.MIN_VALUE);
        dp[0] = 0;

        for (int mask = 0; mask < total; mask++) {

            if (dp[mask] == Long.MIN_VALUE) {
                continue;
            }

            int position = Integer.bitCount(mask) + 1;

            for (int v = 0; v < n; v++) {

                if ((mask & (1 << v)) != 0) {
                    continue;
                }

                if ((mask & prerequisites[v]) == prerequisites[v]) {

                    int newMask = mask | (1 << v);

                    long profit = dp[mask] +
                                  (long) score[v] * position;

                    dp[newMask] = Math.max(dp[newMask], profit);
                }
            }
        }

        return (int) dp[total - 1];
    }
}
