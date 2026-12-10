// Last updated: 10/12/2026, 21:30:05
1class Solution {
2     public void rotate(int[] nums, int k) {
3    
4        int n = nums.length;
5        
6        k=k%n;
7        reverse(0,n-1,nums);
8        reverse(0,k-1,nums);
9        reverse(k,n-1,nums);
10    }
11    
12    void reverse(int s,int e,int[] arr){
13        while(s<e){
14            int temp = arr[s];
15            arr[s] = arr[e];
16            arr[e] = temp;
17            s++;
18            e--;
19        }
20    }
21}
22