// Last updated: 20/12/2026, 00:29:25
1class Solution {
2    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
3        Deque<Integer> st = new ArrayDeque<>();
4        HashMap<Integer,Integer> map = new HashMap<>();
5
6        int[] ans = new int[nums1.length];
7       
8        for (int i = 0; i < nums2.length; i++) {
9
10            while (!st.isEmpty() && nums2[i] > st.peek()) {
11                map.put(st.pop(), nums2[i]);
12            }
13
14            st.push(nums2[i]);
15        }
16
17        for (int i = 0; i < nums1.length; i++) {
18            ans[i] = map.getOrDefault(nums1[i],-1);
19        }
20        return ans;
21    }
22}