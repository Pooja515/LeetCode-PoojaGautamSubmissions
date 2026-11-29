// Last updated: 29/11/2026, 17:53:26
1class Solution {
2    public boolean canPartition(int[] nums) {
3        int n = nums.length;
4        int sum = 0;
5
6        for (int num : nums) {
7            sum += num;
8        }
9
10        if (sum % 2 != 0)
11            return false;
12
13        int target = sum / 2;
14
15        boolean[][] dp = new boolean[n][target + 1];
16
17        for (int i = 0; i < n; i++) {
18            dp[i][0] = true;
19        }
20        if(nums[0] <= target)
21             dp[0][nums[0]] = true;
22
23        for (int i = 1; i < n; i++) {
24            for (int t = 1; t <= target; t++) {
25                boolean nottake = dp[i - 1][t];
26                boolean take = false;
27                if (nums[i] <= t) {
28                    take = dp[i - 1][t - nums[i]];
29                }
30
31                dp[i][t] = take || nottake;
32            }
33        }
34        return dp[n - 1][target];
35    }
36}