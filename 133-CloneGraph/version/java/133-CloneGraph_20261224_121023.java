// Last updated: 24/12/2026, 12:10:23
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
24     // step 1 : handle null
25     if(node == null) return null;
26     //step2 : check if already cloned
27     if(map.containsKey(node)){
28        return map.get(node);
29     }
30     //step3 : create a clone
31     Node clone = new Node(node.val);
32     map.put(node,clone);
33
34     //step4: clone all neighbors
35     for(Node neigh : node.neighbors){
36        clone.neighbors.add(cloneGraph(neigh));
37     }
38     return clone;
39    }
40}