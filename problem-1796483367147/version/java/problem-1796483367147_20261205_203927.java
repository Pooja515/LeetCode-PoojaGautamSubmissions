// Last updated: 05/12/2026, 20:39:27
1class Solution {
2      public int candyDistribution(int numAdults, int numChildren) {
3
4        int adults = numAdults;
5        int children = numChildren + 1;
6
7        int time = 0;
8
9        while (children > 0) {
10
11            int childServed = Math.min(children, 8);
12            children -= childServed;
13
14            int adultServed = Math.min(adults, 4);
15            adults -= adultServed;
16
17            int unused = 12 - childServed - adultServed;
18
19            if (children > 0) {
20                children -= Math.min(children, unused);
21            } else {
22                adults -= Math.min(adults, unused);
23            }
24
25            if (children == 0) {
26                return time;
27            }
28
29            time += 5;
30        }
31
32        return time;
33    }
34}
35