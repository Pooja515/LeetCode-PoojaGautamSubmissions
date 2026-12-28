// Last updated: 28/12/2026, 15:30:52
1class Solution {
2    public int maxProduct(int[] nums) {
3        int pre=1,suff=1, maxi = Integer.MIN_VALUE;
4        for(int i=0;i<nums.length;i++){
5            if(pre == 0) pre=1;
6            if(suff ==0) suff=1;
7            pre *= nums[i];
8            suff *= nums[nums.length-i-1];
9            maxi = Math.max(maxi,Math.max(pre,suff));
10        }
11        return maxi == Integer.MIN_VALUE ? 0:maxi;
12    }
13}