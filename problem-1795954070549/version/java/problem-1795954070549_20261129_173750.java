// Last updated: 29/11/2026, 17:37:50
1class Solution {
2    
3    int[][] memo;
4    public boolean canPartition(int[] nums) {
5        int n = nums.length;
6        int sum = 0;
7
8        for(int num : nums){
9           sum += num;
10        } 
11
12        if(sum % 2 != 0) return false;
13
14        int target = sum/2;
15
16        memo = new int[n][target+1];
17        for(int[] row : memo){
18            Arrays.fill(row,-1);
19        }
20
21        return f(n-1,target ,nums);
22        
23    }
24
25    boolean f(int i ,int target ,int[] nums){
26        if(i==0){
27            return nums[i] == target;
28        }
29
30        if(memo[i][target] != -1) return memo[i][target] == 1;
31
32        boolean nottake = f(i-1,target,nums);
33        boolean take = false;
34        if(nums[i] <= target) {
35            take = f(i-1,target-nums[i],nums);
36        }
37
38         memo[i][target]= (take || nottake) ? 1:0;
39
40         return take || nottake;
41    }
42}