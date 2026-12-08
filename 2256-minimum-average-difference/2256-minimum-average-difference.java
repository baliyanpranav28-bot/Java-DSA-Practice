class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long totalSum = 0;
        for (int i = 0; i < n; i++) {
            totalSum += nums[i];
        }

        long leftSum = 0;
        long minDiff = Long.MAX_VALUE;
        int idx = -1;

        for (int i = 0; i < n; i++) {
            leftSum += nums[i];
            long rightSum = totalSum - leftSum;

            int leftCount = i + 1;
            int rightCount = n - leftCount;

            long leftAvg = leftSum / leftCount;
            long rightAvg = 0;

            if (rightCount == 0) {
                rightAvg = 0;
            } else if (rightCount > 0) {
                rightAvg = rightSum / rightCount;
            } else {
                rightAvg = 0;
            }

            long diff = Math.abs(leftAvg - rightAvg);
            if (diff < minDiff) {
                minDiff = diff;
                idx = i;
            }
        }

        return idx;
    }
}