// Last updated: 30/11/2026, 14:58:10
1class Solution {
2
3    public int fib(int n) {
4        if(n<=1) return n;
5       
6        int prev2 = 0 , prev1 = 1;
7
8        for (int i = 2; i <= n; i++) {
9            int cur = prev2 + prev1 ;
10            prev2 = prev1 ;
11            prev1 = cur ;
12        }
13        return prev1;
14    }
15}