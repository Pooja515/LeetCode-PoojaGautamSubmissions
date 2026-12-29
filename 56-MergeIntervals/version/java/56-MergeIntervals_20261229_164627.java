// Last updated: 29/12/2026, 16:46:27
1class Solution {
2    public int[][] merge(int[][] intervals) {
3        List<int[]> ans = new ArrayList<>();
4        Arrays.sort(intervals,(a, b) -> Integer.compare(a[0], b[0]));
5
6        for (int[] interval : intervals) {
7            if(ans.isEmpty() || interval[0] > ans.get(ans.size() - 1)[1]) {
8                ans.add(interval);
9            }
10            else{
11                int[] last = ans.get(ans.size()-1);
12                last[1] = Math.max(last[1] , interval[1]);
13            }
14        }
15        return ans.toArray(new int[ans.size()][]);
16    }
17}