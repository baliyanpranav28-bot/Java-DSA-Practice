class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
        int n = intervals.length;
        if(n <= 1){
            return 0;
        }
        Arrays.sort(intervals, (a,b) -> a[1] - b[1]);
        int count = 0;
        int endLast = intervals[0][1];
        for(int i =1; i<n; i++){
            int start = intervals[i][0];
            int last = intervals[i][1];
            if(start < endLast){
                count = count+1;
            }else{
                endLast = last;
            }
        }
        return count;
    }
}