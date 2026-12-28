class Solution {
    public int maximumUnits(int[][] boxTypes, int truckSize) {
        Arrays.sort(boxTypes,(a, b) -> b[1] - a[1]);
        int n = boxTypes.length;
        int ans = 0;

        for(int i =0;i<n;i++){
            if(truckSize>=boxTypes[i][0]){
                ans+=(boxTypes[i][1]*boxTypes[i][0]);
                truckSize-=boxTypes[i][0];
            }
            else{
                ans+=truckSize*boxTypes[i][1];
                break;
            }
        }
        return ans;
    }
}