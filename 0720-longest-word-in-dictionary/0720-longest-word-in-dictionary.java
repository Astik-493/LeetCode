class Solution {
    class Node{
        Node [] children;
        boolean eow;
        public Node(){
            children = new Node[26];
            eow = false;
        }
    }
    Node root = new Node();

    public void insert(String s){
        Node curr = root;
        for(int i=0;i<s.length();i++){
            int idx = s.charAt(i) - 'a';

            if(curr.children[idx]==null)
                curr.children[idx] = new Node();
            
            curr = curr.children[idx];
        }
        curr.eow = true;
    }
    String ans = "";

public void dfs(Node curr, StringBuilder sb) {
    for (int i = 0; i < 26; i++) {
        if (curr.children[i] != null && curr.children[i].eow) {
            sb.append((char) (i + 'a'));

            if (sb.length() > ans.length())
                ans = sb.toString();

            dfs(curr.children[i], sb);
            sb.deleteCharAt(sb.length() - 1);
        }
    }
}

    public String longestWord(String[] words) {
        root = new Node();
        StringBuilder sb= new StringBuilder();
        for(String s:words){
            insert(s);
            }
            dfs(root,sb);
            return ans;
    }
}