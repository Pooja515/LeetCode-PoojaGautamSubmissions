// Last updated: 08/12/2026, 02:00:03
1class Solution {
2    public int maxArea(int[] height) {
3        int l=0 , r=height.length-1 , maxarea=0;
4
5        while(l<r){
6            int length = Math.min(height[l],height[r]);
7            int breadth = r-l;
8            maxarea = Math.max(maxarea, (length * breadth));
9
10            if(height[l] < height[r]) l++;
11            else
12                 r--;
13
14        }
15
16        return maxarea;
17    }
18}