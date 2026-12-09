// Last updated: 10/12/2026, 02:13:56
1class Solution {
2    public int change(int amount, int[] coins) {
3        int n= coins.length;
4        int[][] dp = new int[n][amount+1];
5
6        for(int i=0;i<n;i++){
7            dp[i][0] =1;
8            }
9
10            
11        for(int t=0;t <= amount;t++){
12            if(t % coins[0] == 0){
13                dp[0][t] =1;
14            }
15            else{
16                dp[0][t] =0;
17            }
18        }
19      
20       for(int i=1;i<n;i++){
21        for(int t=1;t<=amount;t++){
22
23              int nottake = dp[i-1][t];
24              int take = 0;
25              if(coins[i] <= t){
26                  take = dp[i][t-coins[i]];
27              }
28
29              dp[i][t] = take + nottake;
30        }
31       }
32
33      return dp[n-1][amount];
34    }
35}