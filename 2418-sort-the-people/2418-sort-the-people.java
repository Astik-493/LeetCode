class Solution {
    public String[] sortPeople(String[] names, int[] heights) {
        int n = names.length;
        TreeMap<Integer, String> map = new TreeMap<>((a,b)-> b-a);

        for(int i = 0; i< n; i++)
            map.put(heights[i], names[i]);
        
        String[] ans = new String[n];
        int idx = 0;

        for(String name : map.values()){
            ans[idx] = name;
            idx++;
        }
        return ans;
    }
}