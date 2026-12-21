// Last updated: 21/12/2026, 13:32:07
1class Solution {
2    public int[] dailyTemperatures(int[] temperatures) {
3        int n = temperatures.length;
4        int[] ans = new int[n]; 
5        Deque<Integer> st = new ArrayDeque<>();
6
7        for(int i=0;i<n;i++){
8
9            while(!st.isEmpty() && temperatures[i] > temperatures[st.peek()]){
10               int prev_ind = st.pop();
11               ans[prev_ind] = i-prev_ind;
12            }
13            st.push(i);
14        }
15      return ans;
16    }
17}