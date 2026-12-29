
class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        int size = 1 << n;

        // prereq[i] contains all prerequisites of node i
        int[] prereq = new int[n];

        for (int[] e : edges) {
            prereq[e[1]] |= (1 << e[0]);
        }

        // dp[mask] = maximum profit after processing nodes in mask
        long[] dp = new long[size];
        java.util.Arrays.fill(dp, Long.MIN_VALUE);

        dp[0] = 0;

        for (int mask = 0; mask < size; mask++) {
            if (dp[mask] == Long.MIN_VALUE) continue;

            // Next position is number of processed nodes + 1
            int pos = Integer.bitCount(mask) + 1;

            for (int i = 0; i < n; i++) {
                int bit = 1 << i;

                // Skip already processed nodes
                if ((mask & bit) != 0) continue;

                // All prerequisites must already be processed
                if ((prereq[i] & mask) != prereq[i]) continue;

                int nextMask = mask | bit;

                long profit = dp[mask] + (long) score[i] * pos;

                dp[nextMask] = Math.max(dp[nextMask], profit);
            }
        }

        return (int) dp[size - 1];
    }
}
