// Last updated: 24/12/2026, 12:18:57
1/*
2// Definition for a Node.
3class Node {
4    public int val;
5    public List<Node> neighbors;
6    public Node() {
7        val = 0;
8        neighbors = new ArrayList<Node>();
9    }
10    public Node(int _val) {
11        val = _val;
12        neighbors = new ArrayList<Node>();
13    }
14    public Node(int _val, ArrayList<Node> _neighbors) {
15        val = _val;
16        neighbors = _neighbors;
17    }
18}
19*/
20
21class Solution {
22     HashMap<Node,Node> map = new HashMap<>();   
23    public Node cloneGraph(Node node) {
24
25     // step 1 : handle null
26
27     if(node == null) return null;
28
29     //step2 : check if already cloned
30
31     if(map.containsKey(node)){
32        return map.get(node);
33     }
34
35     //step3 : create a clone
36
37     Node clone = new Node(node.val);
38     map.put(node,clone);
39
40     
41//step4: clone all neighbors
42     
43    for (Node neigh : node.neighbors) {
44
45    // Clone the current original neighbor
46    Node clonedNeighbor = cloneGraph(neigh);
47
48    // Add the cloned neighbor to the cloned node
49    clone.neighbors.add(clonedNeighbor);
50}
51     return clone;
52    }
53}