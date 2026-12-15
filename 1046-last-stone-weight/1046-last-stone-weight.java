class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> pq = new PriorityQueue<>((a,b)-> b - a);

        for(int x : stones)
            pq.add(x);

        while(pq.size()>1){
            int x1 = pq.poll();
            int x2 = pq.poll();

            if(x1!=x2)
                pq.add(x1-x2);
        }
        return pq.isEmpty()?0:pq.poll();
    }
}