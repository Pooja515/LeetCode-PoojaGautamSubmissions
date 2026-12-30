// Last updated: 31/12/2026, 00:42:43
1class Solution {
2    public int characterReplacement(String s, int k) {
3        int[] freq = new int[26];
4
5        int maxfreq=0 , l=0,maxlen =0;
6
7        for(int r=0;r<s.length();r++){
8            char c= s.charAt(r);
9            freq[c-'A']++;
10            maxfreq = Math.max(maxfreq,freq[c-'A']);
11
12            if(r-l+1 - maxfreq >k){
13                char left = s.charAt(l);
14                freq[left-'A']--;
15                l++;
16            }
17             maxlen = Math.max(maxlen , r-l+1);
18
19        }
20
21        return maxlen;
22    }
23}