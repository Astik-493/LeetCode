class Solution {
    public char nextGreatestLetter(char[] letters, char target) {
         TreeSet<Character> set = new TreeSet<>();
        for(char ch: letters)
            set.add(ch);
        
        Character ans = set.higher(target);
        if(ans == null)
            return set.first();
        
        return ans;
    }
}