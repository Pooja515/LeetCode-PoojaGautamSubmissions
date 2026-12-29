// Last updated: 29/12/2026, 15:46:05
1class Solution {
2    public List<Integer> findAnagrams(String s, String p) {
3        List<Integer> ans = new ArrayList<>();
4        int n = s.length() , m=p.length();
5
6        if(n<m) return ans;
7
8        int[] freq=new int[26];
9
10        for(int i=0;i<m;i++){
11            char c= p.charAt(i);
12            freq[c-'a']++;
13        }
14
15        int l=0,cnt=m;
16
17        for(int r=0;r<n;r++){
18
19            char c = s.charAt(r);
20            if(freq[c-'a'] > 0) cnt--;
21            freq[c-'a']--;
22
23           while(r-l+1 == m){
24            if(cnt==0){
25                ans.add(l);
26            }
27
28            char left = s.charAt(l);
29            if(freq[left-'a'] >=0) cnt++;
30            freq[left-'a']++;
31            l++;
32           }
33        }
34
35        return ans;
36    }
37}