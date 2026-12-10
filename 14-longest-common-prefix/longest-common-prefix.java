class Solution {
    class Node {
        Node[] child;
      //  boolean isEnd;
        int count = 0;

        Node() {
            this.child = new Node[26];
        }
    }

    Node root;

    Solution() {
        this.root = new Node();
    }

    void insert(String word) {
        Node current = root;

        for (char x : word.toCharArray()) {
            int index = x - 'a';
            if (current.child[index] == null) {
                current.child[index] = new Node();
            }
            current = current.child[index];
            current.count++;
        }
    }

    StringBuilder ans = new StringBuilder();

    void find(String strs, int n) {
        if (strs.isEmpty()) {
            return;
        }
        Node current = root;
        for (char x : strs.toCharArray()) {
            int index = x - 'a';
            if (current.child[index] != null && current.child[index].count == n) {
                
                ans.append(x);
                current = current.child[index];

            } else {
                return;
            }
        }

    }

    public String longestCommonPrefix(String[] strs) {
        for (String s : strs) {
            if(s.isEmpty()){
                return "";
            }
            insert(s);
        }
        find(strs[0], strs.length);

        return ans.toString();
    }
}