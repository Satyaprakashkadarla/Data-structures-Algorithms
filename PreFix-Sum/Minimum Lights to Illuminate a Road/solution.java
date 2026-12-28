class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] maxRightAtLeft = new int[n];
        java.util.Arrays.fill(maxRightAtLeft, -1);

        for (int i = 0; i < n; i++) {
            int v = lights[i];
            if (v > 0) {
                int left = Math.max(0, i - v);
                int right = Math.min(n - 1, i + v);
                if (right > maxRightAtLeft[left]) {
                    maxRightAtLeft[left] = right;
                }
            }
        }

        int bulbs = 0;
        int nextUncovered = 0;
        int ptr = 0;
        int maxReach = -1;

        while (nextUncovered < n) {
            while (ptr <= nextUncovered && ptr < n) {
                if (maxRightAtLeft[ptr] > maxReach) {
                    maxReach = maxRightAtLeft[ptr];
                }
                ptr++;
            }

            if (maxReach >= nextUncovered) {
                nextUncovered = maxReach + 1;
            } else {
                int pos = Math.min(n - 1, nextUncovered + 1);
                bulbs++;
                nextUncovered = Math.min(n - 1, pos + 1) + 1;
            }
        }

        return bulbs;
    }
}