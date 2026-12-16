class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        if (n <= 1)
            return n;

        int count = 1;
        int prevCount = 0;
        int i = 0;

        while (i < n) {
            int j = i;
            while (j + 1 < n && nums[j] <= nums[j + 1]) {
                j++;
            }
            int len = j - i + 1;
            // Case 1: +1
            count = Math.max(count, Math.min(len + 1, n));

            // Case 2: merge
            if (prevCount > 0) {
                boolean leftChance = (i >= 2) && (nums[i - 2] <= nums[i]);
                boolean currChance = (i >= 1 && i + 1 < n) && (nums[i - 1] <= nums[i + 1]);

                if (leftChance || currChance) {
                    count = Math.max(count, prevCount + len);
                }
                if (len == 1 && i >= 1 && i + 1 < n && nums[i - 1] <= nums[i + 1]) {
                    int k = i + 1;
                    while (k + 1 < n && nums[k] <= nums[k + 1]) {
                        k++;
                    }
                    int nextLen = k - (i + 1) + 1;
                    count = Math.max(count, prevCount + 1 + nextLen);
                }
            }
            prevCount = len;
            i = j + 1;
        }
        return count;
    }
}