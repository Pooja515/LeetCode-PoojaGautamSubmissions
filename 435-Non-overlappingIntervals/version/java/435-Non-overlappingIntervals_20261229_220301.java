// Last updated: 29/12/2026, 22:03:01
1class Solution {
2    public int eraseOverlapIntervals(int[][] intervals) {
3        Arrays.sort(intervals, (a, b) -> Integer.compare(a[1], b[1]));
4        int remove = 0;
5        int[] interval = intervals[0];
6
7        for (int i = 1; i < intervals.length; i++) {
8            if(interval[1] > intervals[i][0]) {
9                remove++;
10
11            }
12            else
13
14                   interval = intervals[i];
15        }
16
17        return remove;
18    }
19}