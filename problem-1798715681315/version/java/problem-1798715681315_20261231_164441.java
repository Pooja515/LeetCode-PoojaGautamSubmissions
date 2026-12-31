// Last updated: 31/12/2026, 16:44:41
1class Solution {
2    public int[] dailyTemperatures(int[] temperatures) {
3        int[]  ans = new int[temperatures.length];
4        Deque<Integer> st = new ArrayDeque<>(); 
5        for(int i=0; i<temperatures.length; i++){
6
7            while(!st.isEmpty() && temperatures[i] > temperatures[st.peek()]){
8                int ind = st.pop();
9                ans[ind] = i-ind;
10            }
11
12           st.push(i);
13        }
14
15        return ans;
16    }
17}