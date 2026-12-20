class Solution {
    public long extremumRatioSum(int[] nums) {
        int[] arr = nums;
        long ans = 0;
        long run = 0;
        for (int i = 0; i < arr.length; i = i + 1) {
            if (i > 0) {
                if (arr[i] == arr[i - 1]) {
                    run = run + 1;
                } else {
                    run = 1;
                }
            } else {
                run = 1;
            }
            ans = ans + run;
        }
        return ans;
    }
}