// Last updated: 28/12/2026, 14:06:09
1class Solution {
2    public int[] productExceptSelf(int[] nums) {
3        int[] ans = new int[nums.length];
4        int pre=1 , suff = 1;
5
6        for(int i=0;i<nums.length;i++){
7            ans[i] = pre;
8            pre *= nums[i];
9        } 
10
11        for(int i=nums.length-1;i>=0;i--){
12            ans[i] *= suff;
13            suff *= nums[i];
14        }
15
16        return ans;
17    }
18}