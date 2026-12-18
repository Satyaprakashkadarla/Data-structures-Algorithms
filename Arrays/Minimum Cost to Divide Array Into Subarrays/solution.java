import java.math.BigInteger;
import java.util.ArrayDeque;
import java.util.Deque;

class Solution {
    private static final long INF = Long.MAX_VALUE / 4;

    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        long[] S = new long[n + 1];
        long[] C = new long[n + 1];

        for (int i = 0; i < n; i++) {
            S[i + 1] = S[i] + nums[i];
            C[i + 1] = C[i] + cost[i];
        }

        long[] prevDp = new long[n + 1];
        java.util.Arrays.fill(prevDp, INF);
        prevDp[0] = 0;

        long ans = INF;

        // t is the 1-based index of the current subarray
        for (int t = 1; t <= n; t++) {
            long[] currDp = new long[n + 1];
            java.util.Arrays.fill(currDp, INF);

            Deque<Integer> deque = new ArrayDeque<>();
            int nextCandidate = t - 1;

            for (int r = t - 1; r < n; r++) {
                // Add valid split points l where prevDp[l] is reachable
                while (nextCandidate <= r) {
                    if (prevDp[nextCandidate] < INF) {
                        addCandidate(deque, prevDp, C, nextCandidate);
                    }
                    nextCandidate++;
                }

                if (deque.isEmpty()) {
                    continue;
                }

                long x = S[r + 1] + (long) k * t;

                // Pop front candidates that are worse than or equal to the next one for current x
                while (deque.size() >= 2) {
                    int a = deque.peekFirst();
                    deque.pollFirst();
                    int b = deque.peekFirst();

                    BigInteger lhs = BigInteger.valueOf(prevDp[b] - prevDp[a]);
                    BigInteger rhs = BigInteger.valueOf(x).multiply(BigInteger.valueOf(C[b] - C[a]));

                    if (lhs.compareTo(rhs) > 0) {
                        // 'a' is strictly better for this x; put it back and stop popping
                        deque.addFirst(a);
                        break;
                    }
                }

                int bestL = deque.peekFirst();
                currDp[r + 1] = prevDp[bestL] + x * (C[r + 1] - C[bestL]);
            }

            prevDp = currDp;
            ans = Math.min(ans, prevDp[n]);
        }

        return ans;
    }

    private void addCandidate(Deque<Integer> deque, long[] dp, long[] C, int c) {
        while (deque.size() >= 2) {
            int last = deque.pollLast();
            int prev = deque.peekLast();

            // Check if 'last' is redundant compared to 'prev' and 'c' (C[prev] < C[last] < C[c])
            BigInteger left = BigInteger.valueOf(dp[last] - dp[prev])
                    .multiply(BigInteger.valueOf(C[c] - C[last]));
            BigInteger right = BigInteger.valueOf(dp[c] - dp[last])
                    .multiply(BigInteger.valueOf(C[last] - C[prev]));

            if (left.compareTo(right) >= 0) {
                continue;
            } else {
                deque.addLast(last);
                break;
            }
        }
        deque.addLast(c);
    }
}