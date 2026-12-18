// Last updated: 18/12/2026, 11:23:41
1class Solution {
2    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
3
4        Deque<Integer> stack = new ArrayDeque<>();
5        Map<Integer, Integer> map = new HashMap<>();
6
7        // Find next greater elements in nums2
8        for (int num : nums2) {
9
10            while (!stack.isEmpty() &&
11                   num > stack.peek()) {
12
13                int smaller = stack.pop();
14                map.put(smaller, num);
15            }
16
17            stack.push(num);
18        }
19
20        // Build answer for nums1
21        int[] ans = new int[nums1.length];
22
23        for (int i = 0; i < nums1.length; i++) {
24
25            ans[i] = map.getOrDefault(nums1[i], -1);
26        }
27
28        return ans;
29    }
30}