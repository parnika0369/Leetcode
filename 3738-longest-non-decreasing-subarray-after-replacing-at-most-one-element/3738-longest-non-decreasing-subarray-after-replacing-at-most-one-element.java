
class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;

        if (n <= 2) return n;

        int[] L = new int[n];
        int[] R = new int[n];

        for (int i = 0; i < n; i++) {
            L[i] = 1;
            R[i] = 1;
        }

        // Calculate left lengths
        for (int i = 1; i < n; i++) {
            if (nums[i] >= nums[i - 1]) {
                L[i] = L[i - 1] + 1;
            }
        }

        // Calculate right lengths
        for (int i = n - 2; i >= 0; i--) {
            if (nums[i] <= nums[i + 1]) {
                R[i] = R[i + 1] + 1;
            }
        }

        int ans = 1;

        for (int i = 0; i < n; i++) {

            int left = (i > 0) ? L[i - 1] : 0;
            int right = (i < n - 1) ? R[i + 1] : 0;

            ans = Math.max(ans, left + 1);
            ans = Math.max(ans, right + 1);

            if (i > 0 && i < n - 1 &&
                nums[i - 1] <= nums[i + 1]) {

                ans = Math.max(ans, left + 1 + right);
            }
        }

        return Math.min(ans, n);
    }
}

