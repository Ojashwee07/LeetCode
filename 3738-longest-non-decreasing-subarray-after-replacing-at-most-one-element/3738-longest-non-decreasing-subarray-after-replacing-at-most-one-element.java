class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        if (n <= 2) return n;

        int noChange = 1;
        int changedEarlier = 1;
        int changedAtCurr = 1;
        int prev2NoChange = 0; // noChange ending at i - 2
        int maxLen = 1;

        for (int i = 1; i < n; i++) {
            int nextNoChange = (nums[i] >= nums[i - 1]) ? noChange + 1 : 1;

            // Replace nums[i] with nums[i - 1] to extend unmodified streak ending at i - 1
            int nextChangedAtCurr = noChange + 1;

            // Keep nums[i]:
            // 1. If nums[i] >= nums[i - 1], extend prior changedEarlier streak
            // 2. If nums[i] < nums[i - 1], we can replace nums[i - 1] with nums[i] -> length 2
            // 3. If i >= 2 and nums[i] >= nums[i - 2], replace nums[i - 1] to bridge i - 2 to i
            int nextChangedEarlier = 1;
            if (nums[i] >= nums[i - 1]) {
                nextChangedEarlier = Math.max(nextChangedEarlier, changedEarlier + 1);
            } else {
                nextChangedEarlier = Math.max(nextChangedEarlier, 2);
            }
            if (i >= 2 && nums[i] >= nums[i - 2]) {
                nextChangedEarlier = Math.max(nextChangedEarlier, prev2NoChange + 2);
            }

            prev2NoChange = noChange;
            noChange = nextNoChange;
            changedEarlier = nextChangedEarlier;
            changedAtCurr = nextChangedAtCurr;

            maxLen = Math.max(maxLen, Math.max(noChange, Math.max(changedEarlier, changedAtCurr)));
        }

        return maxLen;
    }
}