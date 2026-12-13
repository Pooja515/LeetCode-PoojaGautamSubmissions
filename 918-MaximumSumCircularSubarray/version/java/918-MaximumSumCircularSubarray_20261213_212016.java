// Last updated: 13/12/2026, 21:20:16
1class Solution {
2    public int maxSubarraySumCircular(int[] nums) {
3        int totalsum =0;
4        int maxisum =0,minisum =0;
5        int maxi= Integer.MIN_VALUE , mini = Integer.MAX_VALUE;
6
7        for(int num : nums){
8            totalsum += num;
9            maxisum += num;
10            minisum += num;
11
12            maxi = Math.max(maxi,maxisum);
13            mini = Math.min(mini ,minisum);
14
15            if(maxisum < 0) maxisum =0;
16            if(minisum > 0) minisum =0;
17        }
18
19        if(maxi < 0) return maxi;
20        int circularsum = totalsum - mini;
21
22
23        return Math.max(maxi,circularsum);
24    }
25}