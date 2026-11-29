// Last updated: 29/11/2026, 23:39:34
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
15        boolean[] dp = new boolean [target + 1];
16
17        for (int i = 0; i < n; i++) {
18            dp[0] = true;
19        }
20        if(nums[0] <= target)
21             dp[nums[0]] = true;
22
23        for (int i = 1; i < n; i++) {
24             boolean[] cur = new boolean [target + 1];
25            for (int t = 1; t <= target; t++) {
26                boolean nottake = dp[t];
27                boolean take = false;
28                if (nums[i] <= t) {
29                    take = dp[t - nums[i]];
30                }
31
32                cur[t] = take || nottake;
33            }
34            dp = cur;
35        }
36        return dp[target];
37    }
38}