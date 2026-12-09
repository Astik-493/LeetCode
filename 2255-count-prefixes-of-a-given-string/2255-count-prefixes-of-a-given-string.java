class Solution {
    class TrieNode {
        TrieNode[] children = new TrieNode[26];
        int count = 0;
    }
    TrieNode root = new TrieNode();

      public void insert(TrieNode root, String word) {
        TrieNode curr = root;

        for (int i = 0; i < word.length(); i++) {
            int idx = word.charAt(i) - 'a';

            if (curr.children[idx] == null)
                curr.children[idx] = new TrieNode();

            curr = curr.children[idx];
        }

        curr.count++;
    }
    public int search(TrieNode root, String s) {
        TrieNode curr = root;
        int ans = 0;

        for (int i = 0; i < s.length(); i++) {
            int idx = s.charAt(i) - 'a';

            if (curr.children[idx] == null)
                break;

            curr = curr.children[idx];
            ans += curr.count;
        }

        return ans;
    }
    public int countPrefixes(String[] words, String s) {
        for(int i=0;i<words.length;i++)
            insert(root,words[i]);

        return search(root,s);
    }
}