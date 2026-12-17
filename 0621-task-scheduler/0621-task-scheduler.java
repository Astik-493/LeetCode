class Solution {
    public int leastInterval(char[] tasks, int n) {
        int freq [] = new int [26];

        for(int i=0;i<tasks.length;i++)
            freq[tasks[i] - 'A']++;

        PriorityQueue<Integer> pq = new PriorityQueue<>((a,b)-> b-a);

        for(int i=0;i<26;i++){
            if(freq[i]>0)
                pq.add(freq[i]);
        }

        Queue<int []> q = new LinkedList<>();
        int time = 0;

        while(!pq.isEmpty() || !q.isEmpty()){
            time++;
            if(!q.isEmpty() && q.peek()[1]<=time)
                pq.add(q.poll()[0]);

            if (!pq.isEmpty()) {
                int count = pq.poll();
                count--;

                if (count > 0) 
                    q.offer(new int[]{count, time + n + 1});
            }
        }
        return time;
    }
}