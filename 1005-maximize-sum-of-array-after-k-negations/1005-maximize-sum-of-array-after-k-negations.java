class Solution {
    public int largestSumAfterKNegations(int[] nums, int k) {
        PriorityQueue<Integer>pq = new PriorityQueue<>();
        for(int x : nums)
            pq.add(x);

        for(int i=0;i<k;i++){
            int x = pq.poll();
            x = -x;
            pq.add(x);
        }
        int sum = 0;

        while(!pq.isEmpty())
            sum+=pq.poll();

        return sum;
    }
}