class Solution {
    public String getSmallestString(int n, int k) {
        StringBuilder ans = new StringBuilder();

        for(int i =0;i<n;i++){
            int rem = n-i-1;

            for(int j =1;j<=26;j++){
                if(k-j>=rem && k-j<=rem*26){
                    k-=j;
                    ans.append((char)('a'+j-1));
                    break;
                }
            } 
        }
        return ans.toString();
    }
}