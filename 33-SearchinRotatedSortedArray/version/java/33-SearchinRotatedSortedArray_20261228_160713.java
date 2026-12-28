// Last updated: 28/12/2026, 16:07:13
1class Solution {
2    public int search(int[] nums, int target) {
3        int low = 0, high = nums.length - 1;
4        while (low <= high) {
5            int mid = low + (high - low) / 2;
6            if (nums[mid] == target)
7                return mid;
8
9            else if (nums[low] <= nums[mid]) {
10                if (nums[low] <= target && target <= nums[mid]) {
11                    high = mid - 1;
12                } else {
13                    low = mid + 1;
14                }
15            } else {
16
17                if (nums[mid] <= target && target <= nums[high]) {
18                    low = mid + 1;
19                } else {
20                    high = mid - 1;
21                }
22            }
23        }
24        return -1;
25
26    }
27
28}