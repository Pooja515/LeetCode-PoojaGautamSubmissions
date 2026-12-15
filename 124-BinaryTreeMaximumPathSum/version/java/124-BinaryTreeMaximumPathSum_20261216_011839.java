// Last updated: 16/12/2026, 01:18:39
1/**
2 * Definition for a binary tree node.
3 * public class TreeNode {
4 *     int val;
5 *     TreeNode left;
6 *     TreeNode right;
7 *     TreeNode() {}
8 *     TreeNode(int val) { this.val = val; }
9 *     TreeNode(int val, TreeNode left, TreeNode right) {
10 *         this.val = val;
11 *         this.left = left;
12 *         this.right = right;
13 *     }
14 * }
15 */
16class Solution {
17    int maxi = Integer.MIN_VALUE;
18    public int maxPathSum(TreeNode root) {
19        if(root == null) return 0;
20
21        f(root);
22
23        return maxi;
24    }
25    int f(TreeNode root){
26        if(root == null) return 0;
27
28        int l = f(root.left);
29        int r = f(root.right);
30
31        if(l < 0) l=0;
32        if(r < 0) r=0;
33
34        maxi = Math.max(maxi , root.val + l+r);
35
36        return root.val + Math.max(l,r);
37    }
38}