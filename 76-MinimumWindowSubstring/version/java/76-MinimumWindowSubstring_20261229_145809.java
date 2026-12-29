// Last updated: 29/12/2026, 14:58:09
1class Solution {
2    public String minWindow(String s, String t) {
3        int n = s.length(), m = t.length();
4        if (n < m)
5            return "";
6
7        int[] freq = new int[126];
8
9        for (int i = 0; i < m; i++) {
10            freq[t.charAt(i)]++;
11        }
12
13        int cnt = m, l = 0, minlen = Integer.MAX_VALUE,start=0;
14
15        for (int r = 0; r < n; r++) {
16            char c = s.charAt(r);
17            if (freq[c] > 0)
18                cnt--;
19            freq[c]--;
20
21            while(cnt == 0) {
22                if (r - l + 1 < minlen) {
23                    minlen = r - l + 1;
24                    start = l;
25                }
26                if(freq[s.charAt(l)] >=0) cnt++;
27                freq[s.charAt(l)]++;
28                l++;
29            }
30
31        }
32        return minlen == Integer.MAX_VALUE ? "" :s.substring(start,start+minlen);
33    }
34}