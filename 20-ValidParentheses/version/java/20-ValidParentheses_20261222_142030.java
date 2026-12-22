// Last updated: 22/12/2026, 14:20:30
1class Solution {
2    public boolean isValid(String s) {
3        Deque<Character> st = new ArrayDeque<>();
4        for(char c : s.toCharArray()){
5            if( c == '(' || c == '[' || c == '{'){
6                st.push(c);
7            }
8
9            else{
10                    if(st.isEmpty()) return false;
11    
12                    char top = st.pop();
13                    if(c == ')' && top != '(') return false;
14                    if(c == ']' && top != '[') return false;
15                    if(c == '}' && top != '{') return false;
16                
17                }
18        }
19        return st.isEmpty();
20    }
21}