// Last updated: 02/12/2026, 23:55:56
1class Solution {
2    int[][] memo;
3     public int longestPalindromeSubseq(String s) {
4        // code here
5       int n = s.length();
6       
7       String s2 = new StringBuilder(s).reverse().toString();
8       
9       memo = new int[n+1][n+1];
10       for(int[] rows:memo){
11           Arrays.fill(rows,-1);
12       }
13       
14       return f(n-1,n-1,s,s2);
15    }
16    
17    int f(int i , int j , String s1 , String s2){
18        if(i<0 || j<0) return 0;
19        
20        if(memo[i][j] != -1) return memo[i][j];
21        
22        if(s1.charAt(i) == s2.charAt(j)){
23            return memo[i][j] = 1 + f(i-1,j-1,s1,s2);
24        }
25        return memo[i][j] = Math.max(f(i-1,j,s1,s2) , f(i,j-1,s1,s2));
26    }
27}