// Last updated: 30/11/2026, 16:03:25
1class Solution {
2   
3    public int climbStairs(int n) {
4         if(n == 1 || n==2) return n;
5
6         int[] dp = new int[n+1];
7         dp[1] =1;
8         dp[2] =2;
9         for(int i=3;i<=n;i++){
10            dp[i] =  dp[i-1] + dp[i-2]; 
11         }
12
13         return dp[n];
14          
15    }
16}