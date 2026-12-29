// Last updated: 29/12/2026, 18:00:37
1class Solution {
2    public int[][] insert(int[][] intervals, int[] newInterval) {
3        List<int[]> ans = new ArrayList<>();
4
5        int i=0 , n= intervals.length;
6
7            while (i<n && intervals[i][1] < newInterval[0]) {
8                ans.add(intervals[i]);
9                i++;
10            }
11
12            while (i<n && intervals[i][0] <= newInterval[1]) {
13                newInterval[0] = Math.min(intervals[i][0], newInterval[0]);
14                newInterval[1] = Math.max(intervals[i][1], newInterval[1]);
15                i++;
16            }
17
18            ans.add(newInterval);
19
20            while(i<n ){
21                ans.add(intervals[i]);
22                i++;
23            }
24
25            return ans.toArray(new int[ans.size()][]);
26        }
27}