// Last updated: 30/11/2026, 14:50:18
1class Solution {
2    int[] memo;
3    public int fib(int n) {
4        memo = new int[n+1];
5        Arrays.fill(memo,-1);
6        if(n==0 || n==1) return n;
7
8        return f(n);
9    }
10
11    int f(int n){
12        if(n <= 1) return n;
13        if(memo[n] != -1) return memo[n];
14
15        return memo[n] = f(n-1) + f(n-2);
16    }
17}