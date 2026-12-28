// Last updated: 28/12/2026, 18:11:50
1class Solution {
2    public int maxArea(int[] height) {
3        int l=0,r = height.length-1;
4        int maxi=0;
5
6        while(l <= r){
7          int length= Math.min(height[l],height[r]);
8          int b = r-l;
9          int area = length*b;
10          maxi = Math.max(maxi, area);
11
12          if(height[l] <= height[r]) l++;
13          else{
14            r--;
15          }
16        }
17        return maxi;
18    }
19}