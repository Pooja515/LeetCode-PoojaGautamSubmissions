// Last updated: 03/12/2026, 00:02:09
1class Solution {
2
3    public int longestPalindromeSubseq(String s) {
4        int n = s.length();
5
6        String s2 = new StringBuilder(s).reverse().toString();
7
8        int[][] dp = new int[n + 1][n + 1];
9        for (int i = 0; i <= n; i++) {
10            for (int j = 0; j <= n; j++) {
11                if (i == 0 || j == 0) {
12                    dp[i][j] = 0;
13                }
14
15                else {
16                    if (s.charAt(i - 1) == s2.charAt(j - 1)) {
17                        dp[i][j] = 1 + dp[i - 1][j - 1];
18                    } else {
19                        dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
20                    }
21
22                }
23            }
24        }
25        return dp[n][n];
26    }
27}