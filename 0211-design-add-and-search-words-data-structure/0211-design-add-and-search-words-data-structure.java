class TrieNode {
    TrieNode[] children = new TrieNode[26];
    boolean eow = false;
}

class WordDictionary {

    TrieNode root = new TrieNode();

    public WordDictionary() {

    }

    public void addWord(String word) {
        TrieNode curr = root;

        for (int i = 0; i < word.length(); i++) {
            int idx = word.charAt(i) - 'a';

            if (curr.children[idx] == null)
                curr.children[idx] = new TrieNode();

            curr = curr.children[idx];
        }

        curr.eow = true;
    }

    public boolean search(String word) {
        return helper(root, word, 0);
    }

    public boolean helper(TrieNode curr, String word, int i) {

        if (i == word.length())
            return curr.eow;
        char ch = word.charAt(i);

        if (ch != '.') {
            int idx = ch - 'a';

            if (curr.children[idx] == null)
                return false;

            return helper(curr.children[idx], word, i + 1);
        }

        else {
            for (int j = 0; j < 26; j++) {

                if (curr.children[j] != null) {
                    if (helper(curr.children[j], word, i + 1))
                        return true;
                }
            }
        }
        return false;
    }
}