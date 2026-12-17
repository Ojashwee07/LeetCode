class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        int[] leftLen = new int[n];
        int[] rightLen = new int[n];

        leftLen[0] = 1;
        int ans = 1;
        for (int i = 1; i < n; i++) {
            if (i >= 2 && (long) nums[i] - nums[i - 1] == (long) nums[i - 1] - nums[i - 2]) {
                leftLen[i] = leftLen[i - 1] + 1;
            } else {
                leftLen[i] = 2;
            }
            ans = Math.max(ans, leftLen[i]);
        }

        rightLen[n - 1] = 1;
        ans = Math.max(ans, rightLen[n - 1]);
        for (int i = n - 2; i >= 0; i--) {
            if (i + 2 < n && (long) nums[i + 1] - nums[i] == (long) nums[i + 2] - nums[i + 1]) {
                rightLen[i] = rightLen[i + 1] + 1;
            } else {
                rightLen[i] = 2;
            }
            ans = Math.max(ans, rightLen[i]);
        }

        for (int i = 0; i < n; i++) {
            if (i + 1 < n) {
                ans = Math.max(ans, rightLen[i + 1] + 1);
            }
            if (i - 1 >= 0) {
                ans = Math.max(ans, leftLen[i - 1] + 1);
            }
            if (i > 0 && i + 1 < n) {
                long span = (long) nums[i + 1] - nums[i - 1];
                if (span % 2 == 0) {
                    long d = span / 2;
                    long lCount = (i == 1 || (long) nums[i - 1] - nums[i - 2] == d) ? leftLen[i - 1] : 1;
                    long rCount = (i == n - 2 || (long) nums[i + 2] - nums[i + 1] == d) ? rightLen[i + 1] : 1;
                    ans = Math.max(ans, (int) (lCount + 1 + rCount));
                }
            }
        }

        return ans;
    }
}