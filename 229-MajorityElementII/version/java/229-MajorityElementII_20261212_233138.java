// Last updated: 12/12/2026, 23:31:38
1class Solution {
2   public List<Integer> majorityElement(int[] arr) {
3    ArrayList<Integer> ans = new ArrayList<>();
4    // code here
5    int n = arr.length;
6
7    int ele1 = 0, ele2 = 0, cnt1 = 0, cnt2 = 0;
8
9    for (int i = 0; i < n; i++) {
10        
11      if (cnt1 == 0 && arr[i] != ele2) {
12        ele1 = arr[i];
13        cnt1 = 1;
14      }
15
16      else if (cnt2 == 0 && arr[i] != ele1) {
17        ele2 = arr[i];
18        cnt2 = 1;
19      }
20
21      else if (arr[i] == ele1) {
22        cnt1++;
23      } else if (arr[i] == ele2) {
24        cnt2++;
25      } else {
26        cnt1--;
27        cnt2--;
28      }
29    }
30    
31
32    int cnt3 = 0, cnt4 = 0;
33
34    for (int a : arr) {
35      if (a == ele1)  cnt3++;
36      else if (a == ele2) cnt4++;
37    }
38
39    if (cnt3 > n / 3) ans.add(ele1);
40    if (cnt4 > n / 3) ans.add(ele2);
41
42    return ans;
43  }
44}