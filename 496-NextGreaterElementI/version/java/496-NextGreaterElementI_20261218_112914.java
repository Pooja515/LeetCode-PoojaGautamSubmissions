// Last updated: 18/12/2026, 11:29:14
1class Solution {
2    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
3        Deque<Integer> st = new ArrayDeque<>();
4        Map<Integer, Integer> map = new HashMap<>();
5
6        for (int num : nums2) {
7            while (!st.isEmpty() && num > st.peek()) {
8                int smaller = st.pop();
9                map.put(smaller, num);
10            }
11            st.push(num);
12        }
13        int[] ans = new int[nums1.length];
14        for (int i = 0; i < nums1.length; i++) {
15            ans[i] = map.getOrDefault(nums1[i], -1);
16        }
17        return ans;
18    }
19}