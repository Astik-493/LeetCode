class Solution {
    public int[] kthSmallestPrimeFraction(int[] arr, int k) {
         PriorityQueue<int[]> pq = new PriorityQueue<>((a,b) ->Long.compare((long)arr[a[0]] * arr[b[1]],
        (long)arr[b[0]] * arr[a[1]]));
        int n = arr.length;
        for(int i=0;i<n-1;i++)
            pq.add(new int [] {i,n-1});

        for(int i=1;i<k;i++){
            int [] curr = pq.poll();
            int row = curr[0];
            int col = curr[1] - 1;

            if(col>row)
                pq.add(new int []{row,col});
        }

        int ans [] = pq.poll();

        return new int[]{arr[ans[0]],arr[ans[1]]};
    }
}