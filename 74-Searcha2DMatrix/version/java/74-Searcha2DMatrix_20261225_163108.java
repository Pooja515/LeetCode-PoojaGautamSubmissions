// Last updated: 25/12/2026, 16:31:08
1class Solution {
2    public boolean searchMatrix(int[][] matrix, int target) {
3        int m = matrix.length , n = matrix[0].length;
4
5        int low=0 , high = m*n-1;
6
7        while(low<=high){
8            int mid = low + (high-low)/2;
9            int row = mid /n;
10            int col= mid %n;
11            if(matrix[row][col] == target) return true;
12            else if(matrix[row][col] < target) low = mid+1;
13            else
14                  high = mid-1;
15        }
16
17        return false;
18    }
19}