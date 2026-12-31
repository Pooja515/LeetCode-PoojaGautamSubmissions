// Last updated: 01/01/2027, 00:12:35
1class Solution {
2    public int trap(int[] height) {
3        int l=0 , r= height.length-1;
4        int lmax=0 ,rmax=0 , trap=0;
5        while(l<=r){
6          lmax = Math.max(lmax,height[l]);
7          rmax = Math.max(rmax,height[r]);
8
9          if(lmax <= rmax){
10              trap += lmax-height[l];
11              l++;
12          }
13          else{
14            trap += rmax-height[r];
15            r--;
16          }
17
18        }
19        return trap;
20    }
21}