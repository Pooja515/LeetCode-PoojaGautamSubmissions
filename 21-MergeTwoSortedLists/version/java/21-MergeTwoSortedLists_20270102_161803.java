// Last updated: 02/01/2027, 16:18:03
1/**
2 * Definition for singly-linked list.
3 * public class ListNode {
4 *     int val;
5 *     ListNode next;
6 *     ListNode() {}
7 *     ListNode(int val) { this.val = val; }
8 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
9 * }
10 */
11class Solution {
12    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
13        
14        ListNode t1 = list1 , t2 = list2 ;
15        ListNode dummy = new ListNode(0);
16        ListNode temp = dummy;
17        
18        while(t1 != null && t2 != null){
19            if(t1.val <= t2.val){
20                temp.next = t1;
21                t1=t1.next;
22            }
23            else{
24                temp.next = t2;
25                t2=t2.next;
26            }
27            temp=temp.next;
28        }
29
30        if(t1 != null){
31            temp.next=t1;
32        }
33        if(t2 != null){
34            temp.next=t2;
35        }
36
37
38        return dummy.next;
39    }
40}