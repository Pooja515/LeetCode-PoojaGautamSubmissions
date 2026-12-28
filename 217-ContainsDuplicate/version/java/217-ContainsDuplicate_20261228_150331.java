// Last updated: 28/12/2026, 15:03:31
1class Solution {
2    public boolean containsDuplicate(int[] nums) {
3        HashSet<Integer> set = new HashSet<>();
4        for(int i=0;i<nums.length;i++){
5            if(set.contains(nums[i])) return true;
6            set.add(nums[i]);
7        }
8
9        return false;
10    }
11}