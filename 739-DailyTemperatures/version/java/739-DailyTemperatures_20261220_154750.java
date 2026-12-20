// Last updated: 20/12/2026, 15:47:50
1class Solution {
2    public int[] dailyTemperatures(int[] temperatures) {
3        Deque<Integer> st = new ArrayDeque<>();
4        int[] ans = new int[temperatures.length];
5
6        int n = temperatures.length;
7
8        for(int i = n-1 ;i>=0;i--){
9            while(!st.isEmpty() && temperatures[st.peek()] <= temperatures[i]){
10                st.pop();
11            }
12            if(!st.isEmpty()){
13                ans[i]= st.peek()-i;
14            }
15            st.push(i);
16        }
17
18        return ans;
19    }
20}