// Last updated: 29/12/2026, 02:37:21
1class Solution {
2    int maxi=0,start=0;
3    public String longestPalindrome(String s) {
4        
5        for(int i=0;i<s.length();i++){
6            expand(i,i,s);
7            expand(i,i+1,s);
8        }
9
10        return s.substring(start,start + maxi);
11    }
12
13    void expand(int l,int r,String s){
14        while(l>=0 && r<s.length() && s.charAt(l) == s.charAt(r)){
15         
16            l--;r++;
17        }
18        if(r-l-1 > maxi){
19            maxi=r-l-1;
20            start =l+1;
21        }
22    }
23}