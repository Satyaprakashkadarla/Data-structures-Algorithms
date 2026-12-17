class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        int[] left = new int[n];
        int[] right = new int[n];

        left[0] = 1;
        for (int i = 1; i < n; i++) {
            if (i >= 2 && nums[i] - nums[i - 1] == nums[i - 1] - nums[i - 2]) {
                left[i] = left[i - 1] + 1;
            } else {
                left[i] = 2;
            }
        }

        right[n - 1] = 1;
        for (int i = n - 2; i >= 0; i--) {
            if (i + 2 < n && nums[i + 1] - nums[i] == nums[i + 2] - nums[i + 1]) {
                right[i] = right[i + 1] + 1;
            } else {
                right[i] = 2;
            }
        }

        int ans = 2;
        for (int i = 0; i < n; i++) {
            ans = Math.max(ans, Math.min(n, left[i] + 1));
            ans = Math.max(ans, Math.min(n, right[i] + 1));
        }

        for (int i = 1; i < n - 1; i++) {
            int gap = nums[i + 1] - nums[i - 1];
            if (gap % 2 != 0) {
                continue;
            }

            int d = gap / 2;

            int lLen = 1;
            if (left[i - 1] >= 2 && nums[i - 1] - nums[i - 2] == d) {
                lLen = left[i - 1];
            }

            int rLen = 1;
            if (right[i + 1] >= 2 && nums[i + 2] - nums[i + 1] == d) {
                rLen = right[i + 1];
            }

            ans = Math.max(ans, lLen + rLen + 1);
        }

        return ans;
    }
}