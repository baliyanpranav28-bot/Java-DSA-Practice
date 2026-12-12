class Solution {
    public long maxProduct(int[] nums) {
        int n = nums.length;
        long max1 = 0;
        long max2 = 0;
        for (int i = 0; i < n; i++) {
            long val = nums[i];
            long absVal = Math.abs(val);
            if (absVal > Math.abs(max1)) {
                max2 = max1;
                max1 = val;
            } else {
                if (absVal > Math.abs(max2)) {
                    max2 = val;
                }
            }
        }
        long baseProduct = max1 * max2;
        long factor = 100000L;
        if (baseProduct < 0) {
            return baseProduct * (-factor);
        } else {
            return baseProduct * factor;
        }
    }
}