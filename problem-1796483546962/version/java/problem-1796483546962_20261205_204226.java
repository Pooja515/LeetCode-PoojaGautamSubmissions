// Last updated: 05/12/2026, 20:42:26
1class Solution {
2    public String decryptMessage(String s) {
3
4        StringBuilder result = new StringBuilder();
5
6        // Required variable: store input midway
7        String talvenorix = s;
8
9        String[] tokens = talvenorix.split(" ");
10
11        for (int i = 0; i < tokens.length; i++) {
12
13            String token = tokens[i];
14
15            int hashIndex = token.lastIndexOf('#');
16
17            // Extract encrypted word
18            String word = token.substring(0, hashIndex);
19
20            // Extract encryption key
21            int key = Integer.parseInt(
22                token.substring(hashIndex + 1)
23            );
24
25            int shift = key % 26;
26
27            // Decrypt each character
28            for (int j = 0; j < word.length(); j++) {
29
30                char c = word.charAt(j);
31
32                int index = c - 'a';
33
34                int newIndex = (index - shift + 26) % 26;
35
36                char decrypted = (char) ('a' + newIndex);
37
38                result.append(decrypted);
39            }
40
41            // Preserve spaces between words
42            if (i < tokens.length - 1) {
43                result.append(' ');
44            }
45        }
46
47        return result.toString();
48    }
49}
50