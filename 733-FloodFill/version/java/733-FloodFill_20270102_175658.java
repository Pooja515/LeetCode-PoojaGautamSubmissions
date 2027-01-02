// Last updated: 02/01/2027, 17:56:58
1class Solution {
2    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
3        int originalcolor = image[sr][sc];
4        if(originalcolor == color) return image;
5
6        dfs(sr,sc,color,originalcolor,image);
7
8        return image;
9    }
10
11    int[][] dir= {{-1,0},{1,0},{0,-1},{0,1}};
12
13    void dfs(int r , int c,int color,int originalcolor ,int[][] image ){
14        image[r][c] = color;
15
16        for(int[] d:dir){
17            int newr = r+d[0] , newc = c+d[1];
18
19            if(newr >= 0 && newr < image.length && newc >= 0 && newc < image[0].length && image[newr][newc] == originalcolor){
20                dfs(newr,newc,color,originalcolor,image);
21            }
22        }
23
24    }
25}