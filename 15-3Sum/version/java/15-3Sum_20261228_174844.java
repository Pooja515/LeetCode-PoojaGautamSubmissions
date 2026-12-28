// Last updated: 28/12/2026, 17:48:44
1class Solution {
2    public List<List<Integer>> threeSum(int[] nums) {
3        List<List<Integer>> ans = new ArrayList<>();
4        Arrays.sort(nums);
5
6        for(int i=0;i<nums.length;i++){
7            if(i !=0 && nums[i] == nums[i-1]) continue;
8            int j=i+1 , k = nums.length-1;
9
10            while(j<k){
11                int sum = nums[i]+nums[j]+nums[k];
12                if(sum < 0) j++;
13                else if(sum > 0) k--;
14                else{
15                    ans.add(Arrays.asList(nums[i],nums[j],nums[k]));
16                    j++;
17                    k--;
18                    while(j<k && nums[j] == nums[j-1]) j++;
19                    while(j<k && nums[k] == nums[k+1]) k--;
20                }
21
22            }
23        }
24        return ans;
25    }
26}