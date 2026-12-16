class Solution {
    public int minStoneSum(int[] piles, int k) {
        PriorityQueue<Integer> pq = new PriorityQueue<>((a,b)-> b-a);
        for(int x : piles)
            pq.add(x);

        for(int i =0;i<k;i++){
            int x = pq.poll();
            pq.add(x - x/2);
        }
        int sum = 0;

        while(!pq.isEmpty())
            sum+= pq.poll();

        return sum;
    }
}