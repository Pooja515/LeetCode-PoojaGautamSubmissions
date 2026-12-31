// Last updated: 31/12/2026, 17:26:15
1class Solution {
2    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
3       int[] ans = new int[nums1.length] ;
4    
5       HashMap<Integer,Integer> map = new HashMap<>();
6       Deque<Integer> st = new ArrayDeque<>();
7
8       for(int num:nums2){
9         while(!st.isEmpty() && st.peek() < num){
10            map.put(st.pop(),num);
11         }
12         st.push(num);
13
14       }
15
16       for(int i=0;i<nums1.length;i++){
17          ans[i] = map.getOrDefault(nums1[i],-1);
18       }
19
20       return ans;
21    }
22}