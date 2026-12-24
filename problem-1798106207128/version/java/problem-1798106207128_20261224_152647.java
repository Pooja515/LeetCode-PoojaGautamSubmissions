// Last updated: 24/12/2026, 15:26:47
1class Solution {
2    public boolean canJump(int[] nums) {
3       int maxreach =0;
4       for(int i=0;i<nums.length;i++){
5         if(i > maxreach) return false;
6        int farthest = i + nums[i];
7        maxreach = Math.max(maxreach,farthest);
8       } 
9      return true;
10    }
11}