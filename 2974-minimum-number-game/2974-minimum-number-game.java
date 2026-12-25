class Solution {
    public int[] numberGame(int[] nums) {
        int [] ans = new int [nums.length]; 
        PriorityQueue<Integer> pq = new PriorityQueue<>();

        for(int x : nums)   
            pq.add(x);
        int i = 0;
        while(!pq.isEmpty()){
            int x = pq.poll();
            int y = pq.poll();
            ans[i++] = y;
            ans[i++] = x;
        }
        return ans;
    }
}