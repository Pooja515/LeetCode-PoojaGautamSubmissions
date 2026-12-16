// Last updated: 17/12/2026, 02:28:11
1class Solution {
2    public int firstUniqChar(String s) {
3        int[] freq = new int[26];
4
5        for(int i=0;i<s.length();i++){
6            freq[s.charAt(i) -'a']++;
7        }
8
9        for(int i=0;i<s.length();i++){
10            if(freq[s.charAt(i) -'a'] == 1) return i;
11        }
12
13        return -1;
14    }
15}