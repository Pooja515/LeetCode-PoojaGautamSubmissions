// Last updated: 30/11/2026, 16:06:20
1class Solution {
2   
3    public int climbStairs(int n) {
4         if(n == 1 || n==2) return n;
5
6         int prev2 =1 ,prev1 =2;
7         for(int i=3;i<=n;i++){
8            int cur =  prev2 + prev1; 
9            prev2 = prev1;
10            prev1 = cur;
11         }
12
13         return prev1;
14          
15    }
16}