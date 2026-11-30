// Last updated: 30/11/2026, 13:11:51
1class Solution {
2    public int fib(int n) {
3        if(n==0 || n==1) return n;
4
5        return fib(n-1)+fib(n-2);
6    }
7}