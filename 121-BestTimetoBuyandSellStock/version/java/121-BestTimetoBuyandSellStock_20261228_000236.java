// Last updated: 28/12/2026, 00:02:36
1class Solution {
2    public int maxProfit(int[] prices) {
3      int maxi= 0;
4      int buy = prices[0];
5      for(int i=1;i<prices.length;i++){
6        buy = Math.min(buy,prices[i]);
7        int profit = prices[i] - buy;
8        maxi = Math.max(maxi,profit);
9      }  
10
11      return maxi;
12    }
13}