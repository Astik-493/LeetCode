class Solution {
    class TrieNode{
        TrieNode [] children = new TrieNode[26];
        boolean eow = false;
    }
    TrieNode root = new TrieNode();
    public void insert(TrieNode curr,String s){

        for(int i=0;i<s.length();i++){
        int idx = s.charAt(i) - 'a';
            if(curr.children[idx]==null)
                curr.children[idx] = new TrieNode();

            curr = curr.children[idx];
        }
        curr.eow =true;
    }

    public String check(TrieNode curr,String s){
        StringBuilder sb = new StringBuilder();

        for(int i=0;i<s.length();i++){
            int idx = s.charAt(i) - 'a';

            if(curr.children[idx]==null)
                return "";

            curr = curr.children[idx];

            sb.append(s.charAt(i));

            if (curr.eow)
                return sb.toString();
        }
        return "";
    }
    public String replaceWords(List<String> dictionary, String sentence) {
        StringBuilder sb = new StringBuilder();
        TrieNode curr = root;
        for(String s : dictionary)
            insert(curr,s);

        String [] arr = sentence.split(" ");
        for(int i =0;i<arr.length;i++){
            String temp = check(root, arr[i]);

            if (temp.length() == 0)
                sb.append(arr[i]);
            else
                sb.append(temp);

            if (i != arr.length - 1)
                sb.append(" ");
        }
        return sb.toString();  
    }
}