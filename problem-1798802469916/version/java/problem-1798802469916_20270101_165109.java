// Last updated: 01/01/2027, 16:51:09
1class Solution {
2    public int[] maxSlidingWindow(int[] nums, int k) {
3        int n = nums.length;
4        int[] ans = new int[n-k+1];
5        Deque<Integer> dq = new ArrayDeque<>();
6
7        for(int i=0;i<n;i++){
8
9            //step 1 : remove indices outside the window
10             while(!dq.isEmpty() && dq.peekFirst() <= i-k){
11                 dq.pollFirst();
12            }
13
14            //step2 :remove smaller elements from the back
15            while(!dq.isEmpty() && nums[dq.peekLast()] <= nums[i]){
16                dq.pollLast();
17            }
18           
19           //step3 : add curr index
20            dq.offerLast(i);
21
22            //step4 : store maximum when window is complete
23            if(i >= k-1){
24                ans[i-k+1] = nums[dq.peekFirst()];
25            }
26
27        }
28
29        return ans;
30    }
31}