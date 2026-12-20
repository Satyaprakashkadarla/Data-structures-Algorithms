
class Solution {
    public long subArrayRanges(int[] nums) {
        int n = nums.length;
        long sum = 0;

        // Contribution as maximum
        sum += calculate(nums, true);

        // Contribution as minimum
        sum -= calculate(nums, false);

        return sum;
    }

    private long calculate(int[] nums, boolean isMax) {
        int n = nums.length;
        int[] stack = new int[n];
        int top = -1;
        long sum = 0;

        for (int i = 0; i <= n; i++) {

            while (top >= 0 &&
                (i == n ||
                (isMax
                    ? nums[stack[top]] < nums[i]
                    : nums[stack[top]] > nums[i]))) {

                int mid = stack[top--];

                int left = top >= 0 ? stack[top] : -1;
                int right = i;

                long count = (long)(mid - left) * (right - mid);

                sum += (long) nums[mid] * count;
            }

            if (i < n) {
                stack[++top] = i;
            }
        }

        return sum;
    }
}
