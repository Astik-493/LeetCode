class Solution {
    public List<List<Integer>> kSmallestPairs(int[] nums1, int[] nums2, int k) {
        PriorityQueue<int []> pq = new PriorityQueue<>((a,b)-> a[0] - b[0]);
        pq.add(new int []{nums1[0]+nums2[1],0,0});

        HashSet<String>visited = new HashSet<>();
        visited.add("0,0");

        List<List<Integer>> ans = new ArrayList<>();

        while(ans.size()<k && !pq.isEmpty()){
            int [] curr = pq.poll();
            int i = curr[1];
            int j = curr[2];

            List<Integer> temp = new ArrayList<>();
            temp.add(nums1[i]);
            temp.add(nums2[j]);
            ans.add(temp);

            if(i + 1 < nums1.length && !visited.contains((i + 1) + "," + j)){
                pq.add(new int []{nums1[i + 1] + nums2[j], i + 1, j});
                visited.add((i + 1) + "," + j);
            }
            if(j + 1 < nums2.length && !visited.contains(i + "," + (j+1))){
                pq.add(new int [] {nums1[i] + nums2[j+1], i, j+1});
                visited.add(i + "," + (j+1));
            }
        }
        return ans;
    }
}