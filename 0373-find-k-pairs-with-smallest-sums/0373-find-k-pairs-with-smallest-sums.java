class Solution {
    public List<List<Integer>> kSmallestPairs(int[] nums1, int[] nums2, int k) {
         PriorityQueue<int[]> pq = new PriorityQueue<>((a,b) -> Integer.compare(a[0], b[0]));
        List<List<Integer>> ans = new ArrayList<>();

        for(int i = 0; i < Math.min(nums1.length, k); i++)
            pq.add(new int[]{nums1[i] + nums2[0], i, 0});

        while(ans.size() < k && !pq.isEmpty()) {
            int[] curr = pq.poll();
            int i = curr[1];
            int j = curr[2];
            List<Integer> temp = new ArrayList<>();

            temp.add(nums1[i]);
            temp.add(nums2[j]);
            ans.add(temp);

            if(j + 1 < nums2.length) 
                pq.add(new int[]{nums1[i] + nums2[j + 1], i, j + 1});
        }
        return ans;
    }
}