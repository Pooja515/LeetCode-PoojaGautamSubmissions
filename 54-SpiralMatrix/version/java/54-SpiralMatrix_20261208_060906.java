// Last updated: 08/12/2026, 06:09:06
1class Solution {
2    public List<Integer> spiralOrder(int[][] matrix) {
3        List<Integer> ans = new ArrayList<>();
4        if(matrix == null || matrix.length == 0) return ans;
5        int n=matrix.length , m=matrix[0].length;
6
7        int left =0,right=m-1 , top=0,bottom = n-1;
8
9        while(top <= bottom && left <= right){
10            //explore left to right
11            for(int i=left;i <= right ;i++){
12                ans.add(matrix[top][i]);
13            }
14            top++;
15            //explore top to bottom
16            for(int i=top;i<=bottom;i++){
17                   ans.add(matrix[i][right]);
18            }
19            right--;
20
21            //explore right to left
22            if(top<=bottom){
23                for(int i=right;i>=left;i--){
24                       ans.add(matrix[bottom][i]);
25                }
26                bottom--;
27            }
28            //explore bottom to top
29            if(left <= right){
30                for(int i=bottom ;i >= top;i--){
31                       ans.add(matrix[i][left]);
32                }
33                left++;
34            }
35        }
36        return ans;
37    }
38}