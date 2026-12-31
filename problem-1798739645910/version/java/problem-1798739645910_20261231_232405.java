// Last updated: 31/12/2026, 23:24:05
1class MinStack {
2    Deque<Integer> st;
3     Deque<Integer> minst;
4    public MinStack() {
5      st = new ArrayDeque<>();  
6      minst = new ArrayDeque<>();  
7
8    }
9    
10    public void push(int value) {
11        st.push(value);
12        if(minst.isEmpty() || value <= minst.peek()){
13            minst.push(value);
14        }
15    }
16    
17    public void pop() {
18       int remove = st.pop(); 
19       if(remove == minst.peek()){
20        minst.pop();
21       }
22    }
23    
24    public int top() {
25        return st.peek();
26    }
27    
28    public int getMin() {
29        return minst.peek();
30    }
31}
32
33/**
34 * Your MinStack object will be instantiated and called as such:
35 * MinStack obj = new MinStack();
36 * obj.push(value);
37 * obj.pop();
38 * int param_3 = obj.top();
39 * int param_4 = obj.getMin();
40 */