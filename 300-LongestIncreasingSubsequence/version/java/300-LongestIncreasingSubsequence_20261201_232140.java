// Last updated: 01/12/2026, 23:21:40
1class Solution {
2   
3    public int lengthOfLIS(int[] nums) {
4        int n = nums.length;
5        int[][] dp= new int[n+1][n+1];
6
7        for(int ind = n-1 ;ind >= 0 ;ind--){
8            for(int prev_ind = ind-1;prev_ind >= -1;prev_ind--){
9                int take =0;
10                if(prev_ind == -1 || nums[ind]>nums[prev_ind]){
11                take = 1+dp[ind+1][ind+1];
12            }
13            int nottake = 0 + dp[ind+1][prev_ind+1];
14            dp[ind][prev_ind+1] = Math.max(take ,nottake); 
15            }
16        }
17      return dp[0][0];
18    }
19}
20