class Solution {
    public int minimumAverageDifference(int[] nums) {
        long total=0,left=0;
        long min = Long.MAX_VALUE;
        int ans=0;
        for(int x: nums)
            total+=x;
        
        for(int i=0;i<nums.length;i++){
            left+=nums[i];
            long right = total-left;
            long a = left/(i+1);
            long b = (i==nums.length-1)?0:right/(nums.length-i-1);
            long diff = Math.abs(a-b);
            if(diff<min){
                min=diff;
                ans=i;
            }
        }
        return ans;
    }
}