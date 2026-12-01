class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        // HashMap<String,List<String>> map = new HashMap<>();

        // for(String s : strs){
        //     char [] arr = s.toCharArray();
        //     Arrays.sort(arr);
        //     String key = new String(arr);

        //     map.putIfAbsent(key,new ArrayList<>());
        //     map.get(key).add(s);
        // }
        // return new ArrayList<>(map.values());

        for(String s : strs) {
            char[] arr = s.toCharArray();
            Arrays.sort(arr);
            String a = new String(arr);
            insert(a, s);
        }
        ArrayList<List<String>> ans = new ArrayList<>();
        dfs(root, ans);
        return ans;

    }
    class Node {
    Node[] children = new Node[26];
    ArrayList<String> words = new ArrayList<>();
    }
    Node root = new Node();
    public void insert(String a,String s){
        Node curr = root;
        for(int i=0;i<a.length();i++){
            int idx = a.charAt(i) - 'a';

            if(curr.children[idx]==null)
                curr.children[idx] = new Node();
            
            curr = curr.children[idx];
        }
        curr.words.add(s);
    }
    public void dfs(Node curr, ArrayList<List<String>> ans) {
        if (curr == null)
            return;

        if (!curr.words.isEmpty())
            ans.add(curr.words);

        for (int i = 0; i < 26; i++) {
            if (curr.children[i] != null)
                dfs(curr.children[i], ans);
        }
    }

}