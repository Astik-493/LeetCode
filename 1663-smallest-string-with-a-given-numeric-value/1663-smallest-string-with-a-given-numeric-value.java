class Solution {
    public String getSmallestString(int n, int k) {
        StringBuilder ans = new StringBuilder();

        for(int i =0;i<n;i++){
            int rem = n-i-1;
           int val = Math.max(1,k-26*rem);

           ans.append((char)('a'+ val - 1));
           k-=val;
        }
        return ans.toString();
    }
}