class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        if (n <= 2){
         return n;
        }
        int[] pre = new int[n];
        int[] suf = new int[n];
        pre[0] = 1;
        pre[1] = 2;
        suf[n - 1] = 1;
        suf[n - 2] = 2;

        for (int i = 2; i < n; i++) {
            if (nums[i] - nums[i - 1] == nums[i - 1] - nums[i - 2]) {
                pre[i] = pre[i - 1] + 1;
            }
            else {
                pre[i] = 2;
            }
        }
        for (int i = n - 3; i >= 0; i--) {
            if (nums[i + 1] - nums[i] == nums[i + 2] - nums[i + 1]) {
                suf[i] = suf[i + 1] + 1;
            }
            else {
                suf[i] = 2;
            }
        }
        int result = 3;
        for (int i = 0; i < n; i++) {
            result = Math.max(result, Math.min(n, pre[i] + 1));
            result = Math.max(result, Math.min(n, suf[i] + 1));
            if (i > 0 && i + 1 < n && (nums[i + 1] - nums[i - 1]) % 2 == 0) {
                int d = (nums[i + 1] - nums[i - 1]) / 2;
                int left = 1;
                if (i >= 2 && nums[i - 1] - nums[i - 2] == d) {
                    left = pre[i - 1];
                }

                int right = 1;
                if (i + 2 < n && nums[i + 2] - nums[i + 1] == d) {
                    right = suf[i + 1];
                }
                result = Math.max(result, left + right + 1);
            }
        }
        return result;
    }
}