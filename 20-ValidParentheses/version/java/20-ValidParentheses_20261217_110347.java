// Last updated: 17/12/2026, 11:03:47
1class Solution {
2    public boolean isValid(String s) {
3        Deque<Character> dq = new ArrayDeque<>();
4
5        for (char c : s.toCharArray()) {
6            if (c == '(' || c == '{' || c == '[') {
7                dq.push(c);
8            } else {
9                if (dq.isEmpty())
10                    return false;
11                char top = dq.pop();
12
13                if (c == ')' && top != '(')
14                    return false;
15                if (c == '}' && top != '{')
16                    return false;
17                if (c == ']' && top != '[')
18                    return false;
19            }
20        }
21        return dq.isEmpty();
22    }
23}