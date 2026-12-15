class Solution {
    public String[] findRelativeRanks(int[] score) {
       PriorityQueue<int []> pq = new PriorityQueue<>((a,b)-> b[1] - a[1]);

       for(int i=0;i<score.length;i++)
            pq.add(new int []{i,score[i]});

        String [] ans = new String[score.length];
        int i =1;

        while(!pq.isEmpty()){
            int [] curr = pq.poll();
            int idx = curr[0];
            
            if(i==1)
                ans[idx] = "Gold Medal";
            
            else if(i==2)
                ans[idx] = "Silver Medal";

            else if(i==3)
                ans[idx] = "Bronze Medal";

            else 
                ans[idx] = String.valueOf(i);

            i++;
        }
        return ans;
    }
}