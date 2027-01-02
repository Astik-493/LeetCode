class Solution {
    public int balancedStringSplit(String s) {
        int n = s.length();
        int ans = 0;
        if(n<=1)
            return 0;

        int cntL = 0;
        int cntR = 0;

        for(int i =0;i<n;i++){
            if(s.charAt(i)=='L')
                cntL++;
            else 
                cntR++;

            if(cntL==cntR)
                ans++;
        }
        return ans;
    }
}